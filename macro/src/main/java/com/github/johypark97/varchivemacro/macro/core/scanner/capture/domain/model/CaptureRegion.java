package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.awt.Rectangle;
import java.util.Objects;
import java.util.Optional;

public record CaptureRegion<T>(Rectangle region, Optional<T> data) {
    public CaptureRegion {
        Objects.requireNonNull(region);
        Objects.requireNonNull(data);
    }

    public static <T> CaptureRegion<T> of(Rectangle region) {
        return new CaptureRegion<>(region, Optional.empty());
    }

    public CaptureRegion<T> withData(T data) {
        return new CaptureRegion<>(region, Optional.ofNullable(data));
    }
}
