package com.github.johypark97.varchivemacro.macro.integration.api.github;

import com.github.johypark97.varchivemacro.macro.integration.api.github.exception.GitHubApiErrorCode;
import com.github.johypark97.varchivemacro.macro.integration.api.github.json.GitHubContentJson;
import com.github.johypark97.varchivemacro.macro.integration.api.github.json.GitHubReleaseJson;
import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubContent;
import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubRelease;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GitHubApiService {
    private static final Logger log = LoggerFactory.getLogger(GitHubApiService.class);

    private final HttpClient httpClient;
    private final Gson gson;
    private final String owner;
    private final String repository;

    public GitHubApiService(HttpClient httpClient, Gson gson, String owner, String repository) {
        this.httpClient = httpClient;
        this.gson = gson;
        this.owner = owner;
        this.repository = repository;
    }

    /**
     * Fetches the latest release. It is the most recent non-prerelease, non-draft release, sorted
     * by the `created_at` attribute.
     *
     * <p>Note: The `created_at` attribute is the date of the commit used for the release, and not
     * the date when the release was drafted or published.
     *
     * @return The latest release.
     */
    public GitHubRelease fetchLatestRelease() throws IOException, InterruptedException {
        URI uri = GitHubApiUris.latestRelease(owner, repository);
        GitHubReleaseJson json = fetchJson(uri, TypeToken.get(GitHubReleaseJson.class));

        return GitHubJsonMapper.toGitHubRelease(json);
    }

    /**
     * Fetches and returns a list of recent releases. The list is unsorted and contains the
     * prereleases. Also, drafts may be included if the request meets the permission.
     *
     * @return An unsorted list of recent releases.
     */
    public List<GitHubRelease> fetchAllReleases() throws IOException, InterruptedException {
        class GsonTypeToken extends TypeToken<List<GitHubReleaseJson>> {
        }

        URI uri = GitHubApiUris.releases(owner, repository);
        List<GitHubReleaseJson> entries = fetchJson(uri, new GsonTypeToken());

        return entries.stream().map(GitHubJsonMapper::toGitHubRelease).toList();
    }

    public GitHubContent fetchContent(String path) throws IOException, InterruptedException {
        URI uri = GitHubApiUris.content(owner, repository, path);
        GitHubContentJson json = fetchJson(uri, TypeToken.get(GitHubContentJson.class));

        return GitHubJsonMapper.toGitHubContent(json);
    }

    private <T> T fetchJson(URI uri, TypeToken<T> type) throws IOException, InterruptedException {
        String data = fetchString(uri);

        T json;
        try {
            json = gson.fromJson(data, type);
        } catch (JsonParseException e) {
            throw GitHubApiErrorCode.INVALID_RESPONSE.exception("Invalid JSON from " + uri, e);
        }

        if (json == null) {
            throw GitHubApiErrorCode.INVALID_RESPONSE.exception("Empty JSON response from " + uri);
        }

        return json;
    }

    private String fetchString(URI uri) throws IOException, InterruptedException {
        log.atDebug().log("GitHub API request: {}", uri);

        HttpRequest request = HttpRequest.newBuilder(uri)
                .header("Accept", "application/vnd.github+json")
                .header("X-GitHub-Api-Version", "2022-11-28")
                .build();

        HttpResponse<String> httpResponse =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (httpResponse.statusCode() != HttpURLConnection.HTTP_OK) {
            throw GitHubApiErrorCode.UNEXPECTED_HTTP_STATUS.exception(String.format(
                    "GitHub API request to %s returned HTTP %d: %s",
                    uri,
                    httpResponse.statusCode(),
                    httpResponse.body()));
        }

        return httpResponse.body();
    }
}
