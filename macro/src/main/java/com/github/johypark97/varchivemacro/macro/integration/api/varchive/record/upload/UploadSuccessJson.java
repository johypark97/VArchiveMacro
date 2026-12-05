package com.github.johypark97.varchivemacro.macro.integration.api.varchive.record.upload;

import com.google.gson.annotations.Expose;

public record UploadSuccessJson(@Expose boolean success, @Expose boolean update) {
}
