package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.TitleRemap;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository.TitleRemapRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultTitleRemapRepository implements TitleRemapRepository {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultTitleRemapRepository.class);

    private final Map<String, String> titleMap = new HashMap<>();

    @Override
    public void deleteAll() {
        titleMap.clear();
    }

    @Override
    public void save(TitleRemap titleRemap) {
        titleRemap.scannedTitleList().forEach(scannedTitle -> {
            String existingTitle = titleMap.putIfAbsent(scannedTitle, titleRemap.title());
            if (existingTitle != null) {
                LOGGER.warn(
                        "Duplicate scanned title: {} (keeping: {}, ignoring: {})",
                        scannedTitle,
                        existingTitle,
                        titleRemap.title());
            }
        });
    }

    @Override
    public void saveAll(List<TitleRemap> titleRemapList) {
        titleRemapList.forEach(this::save);
    }

    @Override
    public Optional<String> findTitleByScannedTitle(String scannedTitle) {
        return Optional.ofNullable(titleMap.get(scannedTitle));
    }
}
