package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.exception;

import java.io.Serial;

public class SongRecordException extends IllegalArgumentException {
    @Serial
    private static final long serialVersionUID = -7633538857478109233L;

    private final SongRecordErrorCode errorCode;

    SongRecordException(SongRecordErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public SongRecordErrorCode getErrorCode() {
        return errorCode;
    }
}
