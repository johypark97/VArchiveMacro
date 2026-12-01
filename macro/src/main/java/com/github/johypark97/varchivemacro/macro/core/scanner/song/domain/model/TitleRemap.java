package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model;

import java.util.List;
import java.util.Objects;

public record TitleRemap(String title, List<String> scannedTitleList) {
    public TitleRemap {
        Objects.requireNonNull(title);

        scannedTitleList = List.copyOf(scannedTitleList);
    }
}
