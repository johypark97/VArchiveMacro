package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import com.google.common.math.IntMath;

public record Resolution(int width, int height) {
    public Resolution {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive integers.");
        }
    }

    public int widthRatio() {
        return width / IntMath.gcd(width, height);
    }

    public int heightRatio() {
        return height / IntMath.gcd(width, height);
    }
}
