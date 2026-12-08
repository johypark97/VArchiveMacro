package com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception;

import java.io.Serial;

public final class VArchiveApiException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 4719218881010169790L;

    private final VArchiveApiErrorCode errorCode;

    VArchiveApiException(VArchiveApiErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public VArchiveApiErrorCode getErrorCode() {
        return errorCode;
    }
}
