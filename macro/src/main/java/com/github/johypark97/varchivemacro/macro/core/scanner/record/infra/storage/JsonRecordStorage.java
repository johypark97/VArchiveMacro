package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecordTable;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model.RecordJson;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class JsonRecordStorage implements RecordStorage {
    private final Gson gson;
    private final Path recordFilePath;

    public JsonRecordStorage(Gson gson, Path recordFilePath) {
        this.gson = gson;
        this.recordFilePath = recordFilePath;
    }

    @Override
    public List<SongRecordTable> load() throws IOException {
        List<RecordJson> records;
        try (BufferedReader reader = Files.newBufferedReader(recordFilePath)) {
            records = gson.fromJson(reader, new RecordJson.GsonListTypeToken());
        }

        Map<Integer, List<SongRecordTable.Cell>> cellsBySongId = new HashMap<>();

        for (RecordJson record : records) {
            SongRecordTable.Cell cell = RecordJsonMapper.to(record);
            cellsBySongId.computeIfAbsent(record.id(), _ -> new ArrayList<>()).add(cell);
        }

        return cellsBySongId.entrySet()
                .stream()
                .map(entry -> new SongRecordTable(entry.getKey(), entry.getValue()))
                .toList();
    }

    @Override
    public void save(List<SongRecordTable> recordTables) throws IOException {
        List<RecordJson> records = new LinkedList<>();

        for (SongRecordTable table : recordTables) {
            table.recordStream()
                    .forEach(cell -> records.add(RecordJsonMapper.from(table.getSongId(), cell)));
        }

        Files.writeString(recordFilePath, gson.toJson(records));
    }
}
