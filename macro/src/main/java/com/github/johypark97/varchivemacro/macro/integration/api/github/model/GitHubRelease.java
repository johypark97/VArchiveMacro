package com.github.johypark97.varchivemacro.macro.integration.api.github.model;

import com.github.johypark97.varchivemacro.macro.integration.api.github.exception.GitHubApiErrorCode;
import com.github.zafarkhaja.semver.Version;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;

public record GitHubRelease(
        String htmlUrl,
        String tagName,
        String name,
        boolean draft,
        boolean prerelease,
        String createdAt,
        String publishedAt,
        String updatedAt
) {
    public Version version() {
        // if the first letter is 'v', remove it
        String semver = tagName.startsWith("v") ? tagName.substring(1) : tagName;

        return Version.tryParse(semver).orElse(Version.of(0, 1, 0));
    }

    public ZonedDateTime createdAtTime() {
        try {
            return ZonedDateTime.parse(createdAt);
        } catch (DateTimeParseException e) {
            throw GitHubApiErrorCode.INVALID_RELEASE_DATE.exception(
                    "Invalid created_at for release " + tagName + ": " + createdAt,
                    e);
        }
    }
}
