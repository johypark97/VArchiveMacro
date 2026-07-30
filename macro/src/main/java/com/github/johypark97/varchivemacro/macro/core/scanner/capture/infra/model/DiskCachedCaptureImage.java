package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.model;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Objects;
import javax.imageio.ImageIO;

public class DiskCachedCaptureImage implements CaptureImage {
    private final Path path;

    public DiskCachedCaptureImage(Path path) {
        this.path = Objects.requireNonNull(path);
    }

    @Override
    public BufferedImage get() {
        try {
            return ImageIO.read(path.toFile());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
