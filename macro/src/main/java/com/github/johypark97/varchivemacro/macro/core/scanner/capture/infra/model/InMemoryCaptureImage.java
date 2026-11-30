package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.model;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.util.Objects;

public class InMemoryCaptureImage implements CaptureImage {
    private final BufferedImage bufferedImage;

    /**
     * Retains the input image by reference. Its pixels must not be modified after construction.
     */
    public InMemoryCaptureImage(BufferedImage bufferedImage) {
        this.bufferedImage = Objects.requireNonNull(bufferedImage);
    }

    @Override
    public RenderedImage get() {
        return bufferedImage;
    }
}
