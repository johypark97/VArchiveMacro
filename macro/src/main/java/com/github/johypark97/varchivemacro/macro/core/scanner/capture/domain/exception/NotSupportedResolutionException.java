package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception;

import java.io.Serial;

public class NotSupportedResolutionException extends CaptureException {
    @Serial
    private static final long serialVersionUID = -4175436171492621641L;

    private final int width;
    private final int height;

    NotSupportedResolutionException(String message, int width, int height) {
        super(CaptureErrorCode.UNSUPPORTED_RESOLUTION, message);
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
