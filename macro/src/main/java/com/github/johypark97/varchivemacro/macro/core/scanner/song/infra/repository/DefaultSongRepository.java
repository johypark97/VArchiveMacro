package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.comparator.SongPackComparator;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.comparator.SongTitleComparator;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Category;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Pack;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Song;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository.SongRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DefaultSongRepository implements SongRepository {
    private final Map<Integer, Song> songById = new HashMap<>();

    @Override
    public boolean isEmpty() {
        return songById.isEmpty();
    }

    @Override
    public void deleteAll() {
        songById.clear();
    }

    @Override
    public void save(Song song) {
        songById.put(song.songId(), song);
    }

    @Override
    public void saveAll(List<Song> songs) {
        songs.forEach(this::save);
    }

    @Override
    public Optional<Song> findSongById(int songId) {
        return Optional.ofNullable(songById.get(songId));
    }

    @Override
    public List<Song> findAllSongs() {
        return songById.values().stream().sorted(new SongTitleComparator()).toList();
    }

    @Override
    public List<Pack> findAllPacks() {
        return songById.values().stream().map(Song::pack).distinct().sorted().toList();
    }

    @Override
    public List<Category> findAllCategories() {
        return songById.values()
                .stream()
                .map(x -> x.pack().category())
                .distinct()
                .sorted()
                .toList();
    }

    @Override
    public Map<Pack, List<Song>> groupSongsByPack() {
        Map<Pack, List<Song>> songsByPack = new LinkedHashMap<>();

        findAllPacks().forEach(x -> songsByPack.put(x, new ArrayList<>()));

        songById.values()
                .stream()
                .sorted(new SongPackComparator())
                .forEach(x -> songsByPack.get(x.pack()).add(x));

        songsByPack.replaceAll((_, songs) -> List.copyOf(songs));
        return Collections.unmodifiableMap(songsByPack);
    }

    @Override
    public Map<Category, List<Song>> groupSongsByCategory() {
        Map<Category, List<Song>> songsByCategory = new LinkedHashMap<>();

        findAllCategories().forEach(x -> songsByCategory.put(x, new ArrayList<>()));

        songById.values()
                .stream()
                .sorted(new SongPackComparator())
                .forEach(x -> songsByCategory.get(x.pack().category()).add(x));

        songsByCategory.replaceAll((_, songs) -> List.copyOf(songs));
        return Collections.unmodifiableMap(songsByCategory);
    }

    @Override
    public List<Song> findSongsWithDuplicateTitles() {
        return songById.values()
                .stream()
                .collect(Collectors.groupingBy(Song::title))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() > 1)
                .flatMap(entry -> entry.getValue().stream())
                .toList();
    }
}
