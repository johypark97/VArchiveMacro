package com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.upload;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public record UploadRequestJson(
        @Expose @SerializedName("name") String title,
        @Expose String dlc,
        @Expose String composer,
        @Expose int button,
        @Expose String pattern,
        @Expose @SerializedName("score") float rate,
        @Expose int maxCombo
) {
    public UploadRequestJson withDlc(String dlc) {
        return new UploadRequestJson(title, dlc, composer, button, pattern, rate, maxCombo);
    }

    public UploadRequestJson withComposer(String composer) {
        return new UploadRequestJson(title, dlc, composer, button, pattern, rate, maxCombo);
    }
}
