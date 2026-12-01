package com.github.johypark97.varchivemacro.macro.core.scanner.song.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.exception.SongErrorCode;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Category;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Pack;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Song;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository.SongRepository;
import java.util.List;
import java.util.Map;

public class SongService {
    private final SongRepository songRepository;

    public SongService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public boolean hasSongs() {
        return !songRepository.isEmpty();
    }

    public Song getSong(int songId) {
        return songRepository.findSongById(songId)
                .orElseThrow(() -> SongErrorCode.SONG_NOT_FOUND.exception(songId));
    }

    public List<Song> listSongs() {
        return songRepository.findAllSongs();
    }

    public List<Pack> listPacks() {
        return songRepository.findAllPacks();
    }

    public List<Category> listCategories() {
        return songRepository.findAllCategories();
    }

    public Map<Pack, List<Song>> songsByPack() {
        return songRepository.groupSongsByPack();
    }

    public Map<Category, List<Song>> songsByCategory() {
        return songRepository.groupSongsByCategory();
    }

    public List<Song> listSongsWithDuplicateTitles() {
        return songRepository.findSongsWithDuplicateTitles();
    }
}
