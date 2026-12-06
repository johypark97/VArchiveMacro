package com.github.johypark97.varchivemacro.macro.integration.api.github.exception;

import java.io.Serial;

public final class GitHubApiException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 6509615564947768551L;

    private final GitHubApiErrorCode errorCode;

    GitHubApiException(GitHubApiErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public GitHubApiErrorCode getErrorCode() {
        return errorCode;
    }
}
