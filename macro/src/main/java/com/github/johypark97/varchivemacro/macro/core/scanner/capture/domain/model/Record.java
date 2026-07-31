package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.util.Objects;

public record Record(RegionData<Float> rate, RegionData<Boolean> maxCombo) {
    public Record {
        Objects.requireNonNull(rate);
        Objects.requireNonNull(maxCombo);
    }

    public Record withRate(RegionData<Float> rate) {
        return new Record(rate, maxCombo);
    }

    public Record withMaxCombo(RegionData<Boolean> maxCombo) {
        return new Record(rate, maxCombo);
    }
}
