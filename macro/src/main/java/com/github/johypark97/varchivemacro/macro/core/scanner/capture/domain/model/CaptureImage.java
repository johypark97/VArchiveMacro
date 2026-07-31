package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.awt.image.BufferedImage;
import java.util.function.Supplier;

public interface CaptureImage extends Supplier<BufferedImage> {
    default BufferedImage crop(Region region) {
        return get().getSubimage(region.x(), region.y(), region.width(), region.height());
    }

    default Resolution getResolution() {
        BufferedImage image = get();

        return new Resolution(image.getWidth(), image.getHeight());
    }
}
