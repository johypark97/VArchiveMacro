package com.github.johypark97.varchivemacro.macro.common.config.dto;

import com.github.johypark97.varchivemacro.libdesktop.InputKey;
import com.google.gson.annotations.Expose;

public class ShortcutKey {
    @Expose
    public InputKey key;

    @Expose
    public boolean ctrl;

    @Expose
    public boolean alt;

    @Expose
    public boolean shift;
}
