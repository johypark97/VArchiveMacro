package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.song.domain.model.TitleRemap;
import com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.model.TitleJson;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

        Map<Integer, String> clippedTitleMap = new HashMap<>();
        titleJson.clipped().forEach(x -> clippedTitleMap.put(x.id(), x.value()));

        Map<Integer, String> remoteTitleMap = new HashMap<>();
        titleJson.remoteTitle().forEach(x -> remoteTitleMap.put(x.id(), x.value()));

        List<TitleRemap> titleRemapList =
                titleJson.remap().stream().map(x -> new TitleRemap(x.to(), x.from())).toList();

        return new TitleData(clippedTitleMap, remoteTitleMap, titleRemapList);
    }
}
