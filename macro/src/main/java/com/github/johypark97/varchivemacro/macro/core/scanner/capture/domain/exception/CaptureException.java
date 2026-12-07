package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception;

import java.io.Serial;

public class CaptureException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = -1092958883440644413L;

    private final CaptureErrorCode errorCode;

    CaptureException(CaptureErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public CaptureErrorCode getErrorCode() {
        return errorCode;
    }
}
