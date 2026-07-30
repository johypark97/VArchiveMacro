package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.model;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import java.awt.image.BufferedImage;
import java.util.Objects;

public class InMemoryCaptureImage implements CaptureImage {
    private final BufferedImage bufferedImage;

    public InMemoryCaptureImage(BufferedImage bufferedImage) {
        this.bufferedImage = Objects.requireNonNull(bufferedImage);
    }

    @Override
    public BufferedImage get() {
        return bufferedImage;
    }
}
