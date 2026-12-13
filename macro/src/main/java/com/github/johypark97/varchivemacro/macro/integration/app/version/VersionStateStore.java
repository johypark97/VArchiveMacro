package com.github.johypark97.varchivemacro.macro.integration.app.version;

import com.github.johypark97.varchivemacro.macro.integration.api.github.model.GitHubRelease;
import com.github.johypark97.varchivemacro.macro.integration.app.version.model.DataVersion;
import java.util.Optional;

public class VersionStateStore {
    private GitHubRelease latestGitHubRelease;
    private DataVersion latestProgramDataVersion;

    public Optional<GitHubRelease> getLatestGitHubRelease() {
        return Optional.of(latestGitHubRelease);
    }

    public void setLatestGitHubRelease(GitHubRelease value) {
        latestGitHubRelease = value;
    }

    public Optional<DataVersion> getLatestProgramDataVersion() {
        return Optional.of(latestProgramDataVersion);
    }

    public void setLatestProgramDataVersion(DataVersion value) {
        latestProgramDataVersion = value;
    }
}
