package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model;

import java.util.Objects;

public record Category(String name, int priority) implements Comparable<Category> {
    public Category {
        Objects.requireNonNull(name);
    }

    @Override
    public int compareTo(Category o) {
        return Integer.compare(priority(), o.priority());
    }
}
