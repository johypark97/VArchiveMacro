package com.github.johypark97.varchivemacro.macro.integration.app.version.json;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.time.OffsetDateTime;
import java.util.List;

public record DataVersionJson(@Expose OffsetDateTime version, @Expose List<DataFile> files) {
    public record DataFile(
            @Expose String path,
            @Expose @SerializedName("request_path") String requestPath,
            @Expose String hash
    ) {
    }
}
