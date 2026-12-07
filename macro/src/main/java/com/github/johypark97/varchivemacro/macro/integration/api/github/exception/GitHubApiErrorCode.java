package com.github.johypark97.varchivemacro.macro.integration.api.github.exception;

public enum GitHubApiErrorCode {
    UNEXPECTED_HTTP_STATUS("GitHub API request to %s returned HTTP %d: %s"),
    INVALID_RESPONSE("%s from %s"),
    INVALID_RELEASE_DATE("Invalid created_at for release %s: %s");

    private final String message;

    GitHubApiErrorCode(String message) {
        this.message = message;
    }

    public GitHubApiException exception(Object... arguments) {
        return exception(null, arguments);
    }

    public GitHubApiException exception(Throwable cause, Object... arguments) {
        return new GitHubApiException(this, message.formatted(arguments), cause);
    }
}
