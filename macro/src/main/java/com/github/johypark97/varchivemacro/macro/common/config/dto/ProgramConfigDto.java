package com.github.johypark97.varchivemacro.macro.common.config.dto;

import com.google.gson.annotations.Expose;

public class ProgramConfigDto {
    @Expose
    public boolean prereleaseNotification;

    @Expose
    public boolean useSystemProxy;

    @Expose
    public boolean useSystemCertificateStore;
}
