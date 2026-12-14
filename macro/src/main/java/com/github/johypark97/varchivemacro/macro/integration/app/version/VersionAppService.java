package com.github.johypark97.varchivemacro.macro.integration.app.version;

import com.github.johypark97.varchivemacro.macro.common.config.AppConfigService;
import com.github.johypark97.varchivemacro.macro.common.resource.BuildInfo;
import com.github.johypark97.varchivemacro.macro.integration.api.github.GitHubApiService;
import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubContent;
import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubRelease;
import com.github.johypark97.varchivemacro.macro.integration.app.version.exception.VersionErrorCode;
import com.github.johypark97.varchivemacro.macro.integration.app.version.json.DataVersionJson;
import com.github.johypark97.varchivemacro.macro.integration.app.version.model.DataVersion;
import com.github.zafarkhaja.semver.Version;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VersionAppService {
    private static final Logger log = LoggerFactory.getLogger(VersionAppService.class);

    private static final Path DATA_VERSION_REQUEST_BASE_PATH = Path.of("macro");
    private static final String UPDATE_FILE_SUFFIX = ".update";
    private static final String VERSION_JSON_FILENAME = "version.json";

    private final AppConfigService appConfigService;
    private final GitHubApiService gitHubApiService;
    private final VersionStateStore latestVersionStateStore;
    private final Gson gson;

    private final Path dataDirectoryPath;

    public VersionAppService(
            AppConfigService appConfigService,
            GitHubApiService gitHubApiService,
            VersionStateStore latestVersionStateStore,
            Gson gson,
            Path dataDirectoryPath
    ) {
        this.appConfigService = appConfigService;
        this.gitHubApiService = gitHubApiService;
        this.gson = gson;
        this.latestVersionStateStore = latestVersionStateStore;

        this.dataDirectoryPath = dataDirectoryPath;
    }

    public void fetchLatestRelease() throws IOException, InterruptedException {
        boolean prereleaseNotification =
                appConfigService.getConfig().programConfig().prereleaseNotification().value();

        GitHubRelease release;
        if (!prereleaseNotification) {
            release = gitHubApiService.fetchLatestRelease();
        } else {
            List<GitHubRelease> releases = gitHubApiService.fetchAllReleases()
                    .stream()
                    .sorted(Comparator.comparing(GitHubRelease::createdAt).reversed())
                    .toList();

            if (log.isTraceEnabled()) {
                log.trace(
                        "All fetched releases' version: {}",
                        releases.stream()
                                .map(x -> String.format("%s (%s)", x.version(), x.prerelease()))
                                .toList());
            }

            release = releases.stream()
                    .filter(candidate -> !candidate.draft())
                    .findFirst()
                    .orElse(null);
        }

        if (release == null) {
            throw VersionErrorCode.NO_RELEASE_FOUND.exception();
        }

        log.atTrace().log(
                "Found the latest release: {} (isPrerelease: {})",
                release.version(),
                release.prerelease());

        latestVersionStateStore.setLatestGitHubRelease(release);
    }

    public Optional<Version> getLatestProgramVersion() {
        return latestVersionStateStore.getLatestGitHubRelease().map(GitHubRelease::version);
    }

    public Optional<String> getLatestReleaseHtmlUrl() {
        return latestVersionStateStore.getLatestGitHubRelease().map(GitHubRelease::htmlUrl);
    }

    public Optional<Boolean> isLatestReleasePrerelease() {
        return latestVersionStateStore.getLatestGitHubRelease().map(GitHubRelease::prerelease);
    }

    public Version getProgramVersion() {
        return Version.parse(BuildInfo.version);
    }

    public boolean isNewVersionReleased() {
        return getLatestProgramVersion().map(x -> x.isHigherThan(getProgramVersion()))
                .orElse(false);
    }

    public void fetchLatestProgramDataVersion() throws IOException, InterruptedException {
        latestVersionStateStore.setLatestProgramDataVersion(fetchRemoteDataVersion());
    }

    public OffsetDateTime getLatestProgramDataVersion() {
        return latestVersionStateStore.getLatestProgramDataVersion()
                .map(DataVersion::version)
                .orElse(OffsetDateTime.of(LocalDateTime.MIN, ZoneOffset.UTC));
    }

    public OffsetDateTime getProgramDataVersion() throws IOException {
        return readLocalDataVersion().version();
    }

    public boolean isProgramDataUpdated() throws IOException {
        return getLatestProgramDataVersion().isAfter(getProgramDataVersion());
    }

    public void updateProgramData(UpdateProgressHook hook)
            throws IOException, InterruptedException {
        DataVersion latestDataVersion = latestVersionStateStore.getLatestProgramDataVersion()
                .orElseThrow(VersionErrorCode.LATEST_DATA_VERSION_NOT_FETCHED::exception);

        downloadProgramData(latestDataVersion, hook);
    }

    DataVersion readLocalDataVersion() throws IOException {
        Path versionJsonPath = dataDirectoryPath.resolve(VERSION_JSON_FILENAME);

        DataVersionJson json;
        try (BufferedReader reader = Files.newBufferedReader(versionJsonPath)) {
            json = gson.fromJson(reader, DataVersionJson.class);
        }

        return DataVersionJsonMapper.from(json);
    }

    DataVersion fetchRemoteDataVersion() throws IOException, InterruptedException {
        String requestPath = DATA_VERSION_REQUEST_BASE_PATH.resolve(dataDirectoryPath)
                .resolve(VERSION_JSON_FILENAME)
                .toString()
                .replace('\\', '/');

        GitHubContent content = gitHubApiService.fetchContent(requestPath);
        byte[] data = Base64.getMimeDecoder().decode(content.content());
        String jsonString = new String(data, StandardCharsets.UTF_8);
        DataVersionJson dataVersionJson = gson.fromJson(jsonString, DataVersionJson.class);

        return DataVersionJsonMapper.from(dataVersionJson);
    }

    void downloadProgramData(DataVersion remoteDataVersion, UpdateProgressHook hook)
            throws IOException, InterruptedException {
        List<DataVersion.DataFile> files = remoteDataVersion.files();
        int fileCount = files.size();
        int maxStep = fileCount + 1;

        for (int i = 0; i < fileCount; i++) {
            DataVersion.DataFile dataFile = files.get(i);

            Path localDataFilePath = Path.of(dataFile.path());
            log.atDebug().log("checking data file: {}", localDataFilePath);
            hook.accept(i, maxStep, Optional.of(localDataFilePath));

            if (Files.exists(localDataFilePath)) {
                String localDataFileHash = Sha256FileHash.calculate(localDataFilePath);
                if (localDataFileHash.equals(dataFile.hash())) {
                    continue;
                }
            }

            Path downloadPath = Path.of(dataFile.path() + UPDATE_FILE_SUFFIX);
            downloadContent(dataFile.requestPath(), downloadPath);

            log.atDebug().log("overwriting: {} -> {}", downloadPath, localDataFilePath);
            Files.move(downloadPath, localDataFilePath, StandardCopyOption.REPLACE_EXISTING);
        }

        Path localVersionPath = dataDirectoryPath.resolve(VERSION_JSON_FILENAME);
        hook.accept(fileCount, maxStep, Optional.of(localVersionPath));

        Path downloadVersionPath =
                dataDirectoryPath.resolve(VERSION_JSON_FILENAME + UPDATE_FILE_SUFFIX);
        log.atDebug().log("overwriting: {} -> {}", downloadVersionPath, localVersionPath);

        DataVersionJson json = DataVersionJsonMapper.to(remoteDataVersion);
        try (BufferedWriter writer = Files.newBufferedWriter(downloadVersionPath)) {
            writer.write(gson.toJson(json));
            writer.write('\n');
        }

        Files.move(
                downloadVersionPath,
                localVersionPath,
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING);

        hook.accept(maxStep, maxStep, Optional.empty());
    }

    void downloadContent(String requestPath, Path destinationPath)
            throws IOException, InterruptedException {
        GitHubContent content = gitHubApiService.fetchContent(requestPath);

        URL downloadUrl = URI.create(content.downloadUrl()).toURL();

        log.atDebug().log("downloading: {} -> {}", downloadUrl, destinationPath);
        try (InputStream inputStream = downloadUrl.openStream()) {
            Files.copy(inputStream, destinationPath, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
