package com.github.johypark97.varchivemacro.macro.integration.app.version.model;

import java.time.ZonedDateTime;
import java.util.List;

public record DataVersion(ZonedDateTime version, List<DataFile> files) {
    public record DataFile(String path, String requestPath, String hash) {
    }
}
