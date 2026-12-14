package com.github.johypark97.varchivemacro.macro.common.config.dto;

import com.google.gson.annotations.Expose;

public class AppConfigDto {
    @Expose
    public MacroConfigDto macroConfig;

    @Expose
    public ScannerConfigDto scannerConfig;

    @Expose
    public ProgramConfigDto programConfig;
}
