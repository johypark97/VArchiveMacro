package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecordTable;
import java.util.List;
import java.util.Optional;

public interface SongRecordRepository {
    boolean isEmpty();

    void deleteAll();

    void save(SongRecordTable recordTable);

    void saveAll(Iterable<SongRecordTable> recordTables);

    Optional<SongRecordTable> findById(int songId);

    List<SongRecordTable> findAll();
}
