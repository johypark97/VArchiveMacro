package com.github.johypark97.varchivemacro.macro.common.config.dto;

import com.google.gson.annotations.Expose;
import java.util.Set;

public class ScannerConfigDto {
    @Expose
    public ShortcutKey startKey;

    @Expose
    public ShortcutKey stopKey;

    @Expose
    public Set<String> selectedCategory;

    @Expose
    public String accountFile;

    @Expose
    public String cacheDirectory;

    @Expose
    public Boolean autoAnalysis;

    @Expose
    public Integer analyzerThreadCount;

    @Expose
    public Integer captureDelay;

    @Expose
    public Integer keyHoldTime;
}
