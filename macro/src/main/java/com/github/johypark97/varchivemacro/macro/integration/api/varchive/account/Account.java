package com.github.johypark97.varchivemacro.macro.integration.api.varchive.account;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception.VArchiveApiErrorCode;
import java.util.Objects;
import java.util.UUID;

public record Account(int userNo, UUID token) {
    public Account {
        Objects.requireNonNull(token, "token");

        if (userNo <= 0) {
            throw VArchiveApiErrorCode.INVALID_USER_NO.exception();
        }
    }
}
