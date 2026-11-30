package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.RasterFormatException;
import java.awt.image.RenderedImage;
import java.awt.image.WritableRaster;
import java.util.function.Supplier;

/**
 * Supplies images for read-only use. Callers must not modify the returned image or its raster.
 */
public interface CaptureImage extends Supplier<RenderedImage> {
    default BufferedImage crop(Region region) {
        RenderedImage image = get();

        int x = image.getMinX() + region.x();
        int y = image.getMinY() + region.y();
        Rectangle bounds = new Rectangle(x, y, region.width(), region.height());
        Rectangle imageBounds = new Rectangle(
                image.getMinX(),
                image.getMinY(),
                image.getWidth(),
                image.getHeight());

        if (!imageBounds.contains(bounds)) {
            throw new RasterFormatException("Crop region is outside the image");
        }

        ColorModel colorModel = image.getColorModel();
        WritableRaster raster =
                colorModel.createCompatibleWritableRaster(bounds.width, bounds.height);
        image.copyData(raster.createWritableTranslatedChild(x, y));

        return new BufferedImage(colorModel, raster, colorModel.isAlphaPremultiplied(), null);
    }

    default Resolution getResolution() {
        RenderedImage image = get();

        return new Resolution(image.getWidth(), image.getHeight());
    }
}
