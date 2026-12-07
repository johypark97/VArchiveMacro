package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.exception;

import java.util.Locale;

public enum SongErrorCode {
    SONG_NOT_FOUND("Song not found for id: %d");

    private final String message;

    SongErrorCode(String message) {
        this.message = message;
    }

    public SongException exception(Object... arguments) {
        return new SongException(this, String.format(Locale.ROOT, message, arguments));
    }
}
