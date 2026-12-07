package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.domain.exception;

public enum OcrErrorCode {
    INITIALIZATION_FAILED("OCR initialization failed.");

    private final String message;

    OcrErrorCode(String message) {
        this.message = message;
    }

    public OcrException exception(Object... arguments) {
        return exception(null, arguments);
    }

    public OcrException exception(Throwable cause, Object... arguments) {
        return new OcrException(this, message.formatted(arguments), cause);
    }
}
