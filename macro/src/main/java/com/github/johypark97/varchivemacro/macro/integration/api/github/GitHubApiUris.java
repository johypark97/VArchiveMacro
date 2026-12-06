package com.github.johypark97.varchivemacro.macro.integration.api.github;

import java.net.URI;
import java.net.URISyntaxException;

final class GitHubApiUris {
    private GitHubApiUris() {
    }

    static URI content(String owner, String repository, String path) {
        return repositoryUri(owner, repository, "/contents/" + path);
    }

    static URI latestRelease(String owner, String repository) {
        return repositoryUri(owner, repository, "/releases/latest");
    }

    static URI releases(String owner, String repository) {
        return repositoryUri(owner, repository, "/releases");
    }

    private static URI repositoryUri(String owner, String repository, String endpointPath) {
        String path = "/repos/" + owner + "/" + repository + endpointPath;

        try {
            return new URI("https", "api.github.com", path, null);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid GitHub API path: " + path, e);
        }
    }
}
