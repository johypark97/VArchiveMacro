package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.exception;

public enum SongRecordErrorCode {
    RATE_OUT_OF_RANGE;

    public SongRecordException exception() {
        return new SongRecordException(this, "Rate values must be between 0 and 100.");
    }
}
