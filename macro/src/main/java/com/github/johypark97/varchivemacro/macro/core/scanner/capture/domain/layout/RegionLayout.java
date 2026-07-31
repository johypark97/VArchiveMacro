package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.layout;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureButton;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CapturePattern;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Region;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Resolution;

public interface RegionLayout {
    Resolution getResolution();

    Region getTitle();

    Region getRate(CaptureButton button, CapturePattern pattern);

    Region getMaxCombo(CaptureButton button, CapturePattern pattern);
}
