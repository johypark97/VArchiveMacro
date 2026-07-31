package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.layout;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureButton;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CapturePattern;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Region;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Resolution;
import java.util.Objects;

public class TrainingRegionLayout implements RegionLayout {
    private static final int TRAINING_MARGIN = 10;

    private final RegionLayout regionLayout;

    public TrainingRegionLayout(RegionLayout regionLayout) {
        this.regionLayout = Objects.requireNonNull(regionLayout);
    }

    public Region getTrainingTitle() {
        return regionLayout.getTitle().expand(TRAINING_MARGIN);
    }

    @Override
    public Resolution getResolution() {
        return regionLayout.getResolution();
    }

    @Override
    public Region getTitle() {
        return regionLayout.getTitle();
    }

    @Override
    public Region getRate(CaptureButton button, CapturePattern pattern) {
        return regionLayout.getRate(button, pattern);
    }

    @Override
    public Region getMaxCombo(CaptureButton button, CapturePattern pattern) {
        return regionLayout.getMaxCombo(button, pattern);
    }
}
