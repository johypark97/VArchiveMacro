package com.github.johypark97.varchivemacro.macro.core.scanner.domain.model;

public enum Pattern {
    NORMAL(0),
    HARD(1),
    MAXIMUM(2),
    SC(3);

    private final int weight;

    Pattern(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}
