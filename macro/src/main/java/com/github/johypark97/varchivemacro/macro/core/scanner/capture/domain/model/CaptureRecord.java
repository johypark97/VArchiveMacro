package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.util.Objects;

public record CaptureRecord(CaptureRegion<Float> rate, CaptureRegion<Boolean> maxCombo) {
    public CaptureRecord {
        Objects.requireNonNull(rate);
        Objects.requireNonNull(maxCombo);
    }

    public CaptureRecord withRate(CaptureRegion<Float> rate) {
        return new CaptureRecord(rate, maxCombo);
    }

    public CaptureRecord withMaxCombo(CaptureRegion<Boolean> maxCombo) {
        return new CaptureRecord(rate, maxCombo);
    }
}
