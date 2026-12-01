package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.model;

import com.google.gson.annotations.Expose;
import java.util.List;

public record TitleJson(
        @Expose List<ClippedTitleJson> clipped,
        @Expose List<RemappedTitleJson> remap,
        @Expose List<RemoteTitleJson> remoteTitle
) {
    public record ClippedTitleJson(@Expose int id, @Expose String value) {
    }

    public record RemoteTitleJson(@Expose int id, @Expose String value) {
    }

    public record RemappedTitleJson(@Expose String to, @Expose List<String> from) {
    }
}
