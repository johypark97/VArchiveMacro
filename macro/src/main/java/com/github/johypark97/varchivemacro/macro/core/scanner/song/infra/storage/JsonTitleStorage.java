package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.model.TitleJson;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonTitleStorage implements TitleStorage {
    private final Gson gson;
    private final Path titleFilePath;

    public JsonTitleStorage(Gson gson, Path titleFilePath) {
        this.gson = gson;
        this.titleFilePath = titleFilePath;
    }

    @Override
    public TitleData load() throws IOException {
        TitleJson titleJson;
        try (BufferedReader reader = Files.newBufferedReader(titleFilePath)) {
            titleJson = gson.fromJson(reader, TitleJson.class);
        }

        return TitleJsonMapper.toTitleData(titleJson);
    }
}
