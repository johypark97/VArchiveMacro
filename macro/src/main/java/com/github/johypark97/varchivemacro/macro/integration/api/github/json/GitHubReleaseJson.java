package com.github.johypark97.varchivemacro.macro.integration.api.github.json;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public record GitHubReleaseJson(
        @Expose @SerializedName("html_url") String htmlUrl,
        @Expose @SerializedName("tag_name") String tagName,
        @Expose String name,
        @Expose boolean draft,
        @Expose boolean prerelease,
        @Expose @SerializedName("created_at") String createdAt,
        @Expose @SerializedName("published_at") String publishedAt,
        @Expose @SerializedName("updated_at") String updatedAt
) {
}
