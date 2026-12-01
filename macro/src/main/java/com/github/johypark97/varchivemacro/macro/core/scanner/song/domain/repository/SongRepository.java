package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Category;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Pack;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.Song;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SongRepository {
    boolean isEmpty();

    void deleteAll();

    void save(Song song);

    void saveAll(List<Song> songs);

    Optional<Song> findSongById(int songId);

    List<Song> findAllSongs();

    List<Pack> findAllPacks();

    List<Category> findAllCategories();

    /**
     * Returns an unmodifiable map in pack order with unmodifiable song lists in song pack order.
     */
    Map<Pack, List<Song>> groupSongsByPack();

    /**
     * Returns an unmodifiable map in category order with unmodifiable song lists in song pack
     * order.
     */
    Map<Category, List<Song>> groupSongsByCategory();

    List<Song> findSongsWithDuplicateTitles();
}
