package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.TitleRemap;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.model.TitleJson;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class TitleJsonMapper {
    private TitleJsonMapper() {
    }

    static TitleData toTitleData(TitleJson titleJson) {
        Map<Integer, String> clippedTitleBySongId = new HashMap<>();
        titleJson.clipped().forEach(x -> clippedTitleBySongId.put(x.id(), x.value()));

        Map<Integer, String> remoteTitleBySongId = new HashMap<>();
        titleJson.remoteTitle().forEach(x -> remoteTitleBySongId.put(x.id(), x.value()));

        List<TitleRemap> titleRemaps =
                titleJson.remap().stream().map(x -> new TitleRemap(x.to(), x.from())).toList();

        return new TitleData(clippedTitleBySongId, remoteTitleBySongId, titleRemaps);
    }
}
