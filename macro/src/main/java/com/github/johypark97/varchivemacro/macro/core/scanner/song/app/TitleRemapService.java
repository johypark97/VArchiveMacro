package com.github.johypark97.varchivemacro.macro.core.scanner.song.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.repository.TitleRemapRepository;

public class TitleRemapService {
    private final TitleRemapRepository titleRemapRepository;

    public TitleRemapService(TitleRemapRepository titleRemapRepository) {
        this.titleRemapRepository = titleRemapRepository;
    }

    public String remapScannedTitle(String value) {
        return titleRemapRepository.findTitleByScannedTitle(value).orElse(value);
    }
}
