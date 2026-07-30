package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.capturer;

import com.github.johypark97.varchivemacro.libdesktop.AwtRobotHelper;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.capturer.ScreenCapturer;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.model.InMemoryCaptureImage;
import java.awt.Robot;
import java.util.Objects;

public class RobotScreenCapturer implements ScreenCapturer {
    private final Robot robot;

    public RobotScreenCapturer(Robot robot) {
        this.robot = Objects.requireNonNull(robot);
    }

    @Override
    public CaptureImage capture() {
        return new InMemoryCaptureImage(AwtRobotHelper.captureScreenshot(robot));
    }
}
