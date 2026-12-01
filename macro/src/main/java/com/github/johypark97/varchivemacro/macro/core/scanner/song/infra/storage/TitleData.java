package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.TitleRemap;
import java.util.List;
import java.util.Map;

public record TitleData(
        Map<Integer, String> clippedTitleBySongId,
        Map<Integer, String> remoteTitleBySongId,
        List<TitleRemap> titleRemaps
) {
    public TitleData {
        clippedTitleBySongId = Map.copyOf(clippedTitleBySongId);
        remoteTitleBySongId = Map.copyOf(remoteTitleBySongId);
        titleRemaps = List.copyOf(titleRemaps);
    }
}
