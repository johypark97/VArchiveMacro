package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.exception;

public enum SongRecordErrorCode {
    RATE_OUT_OF_RANGE("Rate values must be between 0 and 100.");

    private final String message;

    SongRecordErrorCode(String message) {
        this.message = message;
    }

    public SongRecordException exception(Object... arguments) {
        return new SongRecordException(this, message.formatted(arguments));
    }
}
