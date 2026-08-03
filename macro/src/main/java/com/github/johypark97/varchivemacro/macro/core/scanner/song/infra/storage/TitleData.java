package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.TitleRemap;
import java.util.List;
import java.util.Map;

public record TitleData(
        Map<Integer, String> clippedTitleMap,
        Map<Integer, String> remoteTitleMap,
        List<TitleRemap> titleRemapList
) {
}
