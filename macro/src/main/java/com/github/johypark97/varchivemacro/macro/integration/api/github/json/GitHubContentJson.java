package com.github.johypark97.varchivemacro.macro.integration.api.github.json;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public record GitHubContentJson(
        @Expose @SerializedName("download_url") String downloadUrl,
        @Expose String content,
        @Expose String name,
        @Expose String type
) {
}
