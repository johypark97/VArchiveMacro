package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

public enum CapturePattern {
    NORMAL(0),
    HARD(1),
    MAXIMUM(2),
    SC(3);

    private final int weight;

    CapturePattern(int w) {
        weight = w;
    }

    public int getWeight() {
        return weight;
    }
}
