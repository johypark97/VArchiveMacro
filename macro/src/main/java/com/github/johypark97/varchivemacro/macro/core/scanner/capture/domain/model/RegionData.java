package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.util.Objects;
import java.util.Optional;

/**
 * Region and optional data. The data is retained by reference and must be immutable for the entire
 * value to be immutable.
 */
public record RegionData<T>(Region region, Optional<T> data) {
    public RegionData {
        Objects.requireNonNull(region);
        Objects.requireNonNull(data);
    }

    public static <T> RegionData<T> of(Region region) {
        return new RegionData<>(region, Optional.empty());
    }

    public RegionData<T> withData(T data) {
        return new RegionData<>(region, Optional.ofNullable(data));
    }
}
