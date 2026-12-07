package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.exception;

import java.io.Serial;

public class SongException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 3124927890011131455L;

    private final SongErrorCode errorCode;

    SongException(SongErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public SongErrorCode getErrorCode() {
        return errorCode;
    }
}
