package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecordTable;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.repository.SongRecordRepository;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class DefaultSongRecordRepository implements SongRecordRepository {
    private final Map<Integer, SongRecordTable> recordTableBySongId = new ConcurrentHashMap<>();

    @Override
    public boolean isEmpty() {
        return recordTableBySongId.isEmpty();
    }

    @Override
    public void deleteAll() {
        recordTableBySongId.clear();
    }

    @Override
    public void save(SongRecordTable recordTable) {
        recordTableBySongId.put(recordTable.getSongId(), recordTable);
    }

    @Override
    public void saveAll(Iterable<SongRecordTable> recordTables) {
        recordTables.forEach(this::save);
    }

    @Override
    public Optional<SongRecordTable> findById(int songId) {
        return Optional.ofNullable(recordTableBySongId.get(songId));
    }

    @Override
    public List<SongRecordTable> findAll() {
        return recordTableBySongId.values().stream().toList();
    }
}
