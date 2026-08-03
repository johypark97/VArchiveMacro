package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

import java.io.IOException;

public interface TitleStorage {
    TitleData load() throws IOException;
}
