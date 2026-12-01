package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.exception;

import java.util.NoSuchElementException;

public enum SongErrorCode {
    SONG_NOT_FOUND("Song not found for id: ");

    private final String message;

    SongErrorCode(String message) {
        this.message = message;
    }

    public NoSuchElementException exception(int songId) {
        return new NoSuchElementException(message + songId);
    }
}
