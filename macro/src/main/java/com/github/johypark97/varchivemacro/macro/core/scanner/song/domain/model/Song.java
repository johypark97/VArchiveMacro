package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model;

import java.util.Objects;

public record Song(
        int songId,
        String title,
        String composer,
        int priority,
        Pack pack,
        String clippedTitle,
        String remoteTitle
) {
    public Song {
        Objects.requireNonNull(title);
        Objects.requireNonNull(composer);
        Objects.requireNonNull(pack);
        Objects.requireNonNull(clippedTitle);
        Objects.requireNonNull(remoteTitle);
    }

    public Song(int songId, String title, String composer, int priority, Pack pack) {
        this(songId, title, composer, priority, pack, title, title);
    }

    public Song withTitles(String clippedTitle, String remoteTitle) {
        return new Song(songId, title, composer, priority, pack, clippedTitle, remoteTitle);
    }
}
