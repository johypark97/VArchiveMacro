package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.domain.exception;

import java.io.Serial;

public class OcrException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 7161734178240401927L;

    private final OcrErrorCode errorCode;

    OcrException(OcrErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public OcrErrorCode getErrorCode() {
        return errorCode;
    }
}
