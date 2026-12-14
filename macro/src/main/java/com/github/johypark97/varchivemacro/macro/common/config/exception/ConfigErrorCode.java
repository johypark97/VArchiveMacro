package com.github.johypark97.varchivemacro.macro.common.config.exception;

public enum ConfigErrorCode {
    ALREADY_INITIALIZED("AppConfigManager is already initialized."),
    NOT_INITIALIZED("AppConfigManager is not initialized.");

    private final String message;

    ConfigErrorCode(String message) {
        this.message = message;
    }

    public ConfigException exception(Object... args) {
        return new ConfigException(this, message.formatted(args));
    }
}
