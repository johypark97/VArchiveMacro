package com.github.johypark97.varchivemacro.macro.core.scanner.song.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Song;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository.SongRepository;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository.TitleRemapRepository;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage.SongStorage;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage.TitleData;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage.TitleStorage;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SongStorageService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SongStorageService.class);

    private final SongRepository songRepository;
    private final SongStorage songStorage;
    private final TitleRemapRepository titleRemapRepository;
    private final TitleStorage titleStorage;

    public SongStorageService(
            SongRepository songRepository,
            SongStorage songStorage,
            TitleRemapRepository titleRemapRepository,
            TitleStorage titleStorage
    ) {
        this.songRepository = songRepository;
        this.songStorage = songStorage;
        this.titleRemapRepository = titleRemapRepository;
        this.titleStorage = titleStorage;
    }

    private static void warnOrphanSongId(
            String name,
            Set<Integer> targetSongIdSet,
            Set<Integer> songIdSet
    ) {
        targetSongIdSet.stream()
                .filter(x -> !songIdSet.contains(x))
                .forEach(x -> LOGGER.warn("Orphan {} entry: songId={}", name, x));
    }

    public void load() throws IOException, SQLException {
        List<Song> songList = songStorage.load();
        TitleData titleData = titleStorage.load();

        Set<Integer> songIdSet = songList.stream().map(Song::songId).collect(Collectors.toSet());
        warnOrphanSongId("clipped title", titleData.clippedTitleMap().keySet(), songIdSet);
        warnOrphanSongId("remote title", titleData.remoteTitleMap().keySet(), songIdSet);

        List<Song> mergedSongList =
                songList.stream().map(x -> x.withTitles(
                        titleData.clippedTitleMap().getOrDefault(x.songId(), x.title()),
                        titleData.remoteTitleMap().getOrDefault(x.songId(), x.title()))).toList();

        songRepository.deleteAll();
        titleRemapRepository.deleteAll();

        songRepository.saveAll(mergedSongList);
        titleRemapRepository.saveAll(titleData.titleRemapList());
    }
}
