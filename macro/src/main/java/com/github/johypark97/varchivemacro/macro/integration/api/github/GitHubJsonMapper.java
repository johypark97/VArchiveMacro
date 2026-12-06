package com.github.johypark97.varchivemacro.macro.integration.api.github;

import com.github.johypark97.varchivemacro.macro.integration.api.github.json.GitHubContentJson;
import com.github.johypark97.varchivemacro.macro.integration.api.github.json.GitHubReleaseJson;
import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubContent;
import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubRelease;

public final class GitHubJsonMapper {
    public static GitHubContent toGitHubContent(GitHubContentJson json) {
        return new GitHubContent(json.downloadUrl(), json.content(), json.name(), json.type());
    }

    public static GitHubRelease toGitHubRelease(GitHubReleaseJson json) {
        return new GitHubRelease(
                json.htmlUrl(),
                json.tagName(),
                json.name(),
                json.draft(),
                json.prerelease(),
                json.createdAt(),
                json.publishedAt(),
                json.updatedAt());
    }
}
