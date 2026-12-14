package com.github.johypark97.varchivemacro.macro.common.config.dto;

import com.google.gson.annotations.Expose;

public class ProgramConfigDto {
    @Expose
    public Boolean prereleaseNotification;

    @Expose
    public Boolean useSystemProxy;

    @Expose
    public Boolean useSystemCertificateStore;
}
