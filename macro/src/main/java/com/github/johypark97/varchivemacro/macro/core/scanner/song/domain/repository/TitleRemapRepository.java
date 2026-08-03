package com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.TitleRemap;
import java.util.List;
import java.util.Optional;

public interface TitleRemapRepository {
    void deleteAll();

    void save(TitleRemap titleRemap);

    void saveAll(List<TitleRemap> titleRemapList);

    Optional<String> findTitleByScannedTitle(String scannedTitle);
}
