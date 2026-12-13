package com.github.johypark97.varchivemacro.macro.integration.app.version.exception;

import java.io.Serial;

public final class VersionException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 4803828540392709797L;

    private final VersionErrorCode errorCode;

    VersionException(VersionErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public VersionErrorCode getErrorCode() {
        return errorCode;
    }
}
