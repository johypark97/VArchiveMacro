package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception;

import java.util.NoSuchElementException;

public enum CaptureErrorCode {
    CAPTURE_NOT_FOUND("Capture not found for id: ");

    private final String message;

    CaptureErrorCode(String message) {
        this.message = message;
    }

    public NoSuchElementException exception(int captureId) {
        return new NoSuchElementException(message + captureId);
    }
}
