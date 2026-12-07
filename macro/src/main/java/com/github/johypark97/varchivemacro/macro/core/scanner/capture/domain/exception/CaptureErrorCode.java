package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception;

public enum CaptureErrorCode {
    CAPTURE_NOT_FOUND("Capture not found for id: %s"),
    UNSUPPORTED_RESOLUTION("Not supported resolution: %sx%s"),
    INVALID_RESOLUTION("Width and height must be positive integers."),
    CAPTURE_IMAGE_MISMATCH("Capture image does not match for id: %s"),
    CROP_REGION_OUT_OF_BOUNDS("Crop region is outside the image");

    private final String message;

    CaptureErrorCode(String message) {
        this.message = message;
    }

    public static NotSupportedResolutionException unsupportedResolution(int width, int height) {
        String message = UNSUPPORTED_RESOLUTION.message.formatted(width, height);
        return new NotSupportedResolutionException(message, width, height);
    }

    public CaptureException exception(Object... arguments) {
        return new CaptureException(this, message.formatted(arguments));
    }
}
