package com.github.johypark97.varchivemacro.macro.integration.api.github.exception;

public enum GitHubApiErrorCode {
    UNEXPECTED_HTTP_STATUS,
    INVALID_RESPONSE,
    INVALID_RELEASE_DATE;

    public GitHubApiException exception(String message) {
        return exception(message, null);
    }

    public GitHubApiException exception(String message, Throwable cause) {
        return new GitHubApiException(this, message, cause);
    }
}
