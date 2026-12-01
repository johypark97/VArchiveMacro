package com.github.johypark97.varchivemacro.macro.core.scanner.domain.model;

public enum Button {
    B4(0),
    B5(1),
    B6(2),
    B8(3);

    private final int weight;

    Button(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}
