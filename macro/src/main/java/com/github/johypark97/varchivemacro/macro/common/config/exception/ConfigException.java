package com.github.johypark97.varchivemacro.macro.common.config.exception;

import java.io.Serial;

public class ConfigException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 3507311065001205965L;

    private final ConfigErrorCode errorCode;

    ConfigException(ConfigErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public ConfigErrorCode getErrorCode() {
        return errorCode;
    }
}
