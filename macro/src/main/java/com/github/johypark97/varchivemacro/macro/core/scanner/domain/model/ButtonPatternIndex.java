package com.github.johypark97.varchivemacro.macro.core.scanner.domain.model;

public final class ButtonPatternIndex {
    private static final int PATTERN_COUNT = Pattern.values().length;

    public static final int SLOT_COUNT = Button.values().length * PATTERN_COUNT;

    private ButtonPatternIndex() {
    }

    public static int indexOf(Button button, Pattern pattern) {
        return button.getWeight() * PATTERN_COUNT + pattern.getWeight();
    }
}
