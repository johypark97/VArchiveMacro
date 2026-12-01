package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model;

public enum RecordJsonErrorCode {
    INVALID_BUTTON_VALUE;

    RecordJsonException exception(int value) {
        return new RecordJsonException(this, "Invalid button value: " + value);
    }
}
