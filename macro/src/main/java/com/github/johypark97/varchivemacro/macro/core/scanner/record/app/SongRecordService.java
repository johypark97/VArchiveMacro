package com.github.johypark97.varchivemacro.macro.core.scanner.record.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecordTable;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.repository.SongRecordRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SongRecordService {
    private static final Logger log = LoggerFactory.getLogger(SongRecordService.class);

    private final SongRecordRepository songRecordRepository;

    public SongRecordService(SongRecordRepository songRecordRepository) {
        this.songRecordRepository = songRecordRepository;
    }

    public boolean hasRecordTables() {
        return !songRecordRepository.isEmpty();
    }

    public void clearAllRecordTables() {
        songRecordRepository.deleteAll();
    }

    public void upsertRecordTable(SongRecordTable recordTable) {
        songRecordRepository.save(recordTable);
    }

    public void upsertRecordTables(Iterable<SongRecordTable> recordTables) {
        songRecordRepository.saveAll(recordTables);
    }

    public SongRecordTable getRecordTable(int songId) {
        return songRecordRepository.findById(songId).orElseGet(() -> {
            log.info(
                    "No song record table found for song ID {}. Returning an empty table.",
                    songId);
            return new SongRecordTable(songId);
        });
    }

    public List<SongRecordTable> listRecordTables() {
        return songRecordRepository.findAll();
    }
}
