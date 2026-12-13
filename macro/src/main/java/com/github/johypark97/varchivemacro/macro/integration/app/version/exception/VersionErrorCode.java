package com.github.johypark97.varchivemacro.macro.integration.app.version.exception;

public enum VersionErrorCode {
    NO_RELEASE_FOUND("No release found."),
    LATEST_DATA_VERSION_NOT_FETCHED("The latest program data version has not been fetched.");

    private final String message;

    VersionErrorCode(String message) {
        this.message = message;
    }

    public VersionException exception(Object... arguments) {
        return new VersionException(this, message.formatted(arguments));
    }
}
