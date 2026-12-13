package com.github.johypark97.varchivemacro.macro.integration.app.version;

import com.github.johypark97.varchivemacro.macro.integration.app.version.json.DataVersionJson;
import com.github.johypark97.varchivemacro.macro.integration.app.version.model.DataVersion;

final class DataVersionJsonMapper {
    private DataVersionJsonMapper() {
    }

    static DataVersion from(DataVersionJson json) {
        return new DataVersion(
                json.version(),
                json.files()
                        .stream()
                        .map(x -> new DataVersion.DataFile(x.path(), x.requestPath(), x.hash()))
                        .toList());
    }

    static DataVersionJson to(DataVersion dataVersion) {
        return new DataVersionJson(
                dataVersion.version(),
                dataVersion.files()
                        .stream()
                        .map(x -> new DataVersionJson.DataFile(x.path(), x.requestPath(), x.hash()))
                        .toList());
    }
}
