package com.github.johypark97.varchivemacro.macro.common.config.dto;

import com.google.gson.annotations.Expose;

public class MacroConfigDto {
    @Expose
    public ShortcutKey startDownKey;

    @Expose
    public ShortcutKey startUpKey;

    @Expose
    public ShortcutKey stopKey;

    @Expose
    public ShortcutKey uploadKey;

    @Expose
    public MacroClientModeDto clientMode;

    @Expose
    public Integer count;

    @Expose
    public Integer keyHoldTime;

    @Expose
    public Integer postCaptureDelay;

    @Expose
    public Integer songSwitchingTime;
}
