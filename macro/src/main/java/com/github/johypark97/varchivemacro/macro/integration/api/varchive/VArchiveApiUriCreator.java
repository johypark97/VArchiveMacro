package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.account.Account;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception.VArchiveApiErrorCode;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.regex.Pattern;

public class VArchiveApiUriCreator {
    private static final Pattern DJ_NAME_PATTERN = Pattern.compile("[가-힣A-Za-z0-9_-]{2,20}");

    private final URI BASE_URI;

    public VArchiveApiUriCreator(String baseUri) {
        BASE_URI = URI.create(baseUri);
    }

    public URI createRecordFetchUri(String djName, Button button) {
        Objects.requireNonNull(djName);
        if (!DJ_NAME_PATTERN.matcher(djName).matches()) {
            throw VArchiveApiErrorCode.INVALID_DJ_NAME.exception();
        }

        String encodedDjName = URLEncoder.encode(djName, StandardCharsets.UTF_8);

        return BASE_URI.resolve("api/v2/archive/%s/button/%d".formatted(
                encodedDjName,
                button.toInt()));
    }

    public URI createRecordUploadUri(Account account) {
        return BASE_URI.resolve("client/open/%d/score".formatted(account.userNo()));
    }
}
