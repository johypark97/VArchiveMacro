package com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception;

public enum VArchiveApiErrorCode {
    API_ERROR_RESPONSE("V-Archive API returned HTTP %d: %s"),
    UNEXPECTED_HTTP_STATUS("V-Archive API returned unexpected HTTP status %d"),
    INVALID_DJ_NAME(
            "DJ name must be 2 to 20 characters using Hangul syllables, ASCII letters, digits, underscores, or hyphens"),
    INVALID_USER_NO("userNo must be a positive integer"),
    INVALID_ACCOUNT_FILE("Invalid V-Archive account file");

    private final String message;

    VArchiveApiErrorCode(String message) {
        this.message = message;
    }

    public VArchiveApiException exception(Object... arguments) {
        return exception(null, arguments);
    }

    public VArchiveApiException exception(Throwable cause, Object... arguments) {
        return new VArchiveApiException(this, message.formatted(arguments), cause);
    }
}
