package com.github.johypark97.varchivemacro.macro.integration.api.varchive.account;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception.VArchiveApiErrorCode;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception.VArchiveApiException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AccountFileReader {
    private final AccountFilePathProvider accountFilePathProvider;

    public AccountFileReader(AccountFilePathProvider accountFilePathProvider) {
        this.accountFilePathProvider = Objects.requireNonNull(accountFilePathProvider);
    }

    public Account read() throws IOException {
        String firstLine;
        try (Stream<String> stream = Files.lines(accountFilePathProvider.getAccountFilePath())) {
            firstLine = stream.findFirst()
                    .orElseThrow(VArchiveApiErrorCode.INVALID_ACCOUNT_FILE::exception);
        }

        String regex = "^(\\d+)\\s(%s)$".formatted(createUuidRegex());
        Matcher matcher = Pattern.compile(regex).matcher(firstLine);
        if (!matcher.find()) {
            throw VArchiveApiErrorCode.INVALID_ACCOUNT_FILE.exception();
        }

        int userNo;
        try {
            userNo = Integer.parseInt(matcher.group(1));
        } catch (NumberFormatException e) {
            throw VArchiveApiErrorCode.INVALID_ACCOUNT_FILE.exception(e);
        }

        UUID token = UUID.fromString(matcher.group(2));

        try {
            return new Account(userNo, token);
        } catch (VArchiveApiException e) {
            if (e.getErrorCode() == VArchiveApiErrorCode.INVALID_USER_NO) {
                throw VArchiveApiErrorCode.INVALID_ACCOUNT_FILE.exception(e);
            }

            throw e;
        }
    }

    protected String createUuidRegex() {
        return Stream.of(8, 4, 4, 4, 12)
                .map("[0-9A-Fa-f]{%d}"::formatted)
                .collect(Collectors.joining("-"));
    }
}
