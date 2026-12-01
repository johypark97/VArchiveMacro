package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model;

import java.util.Objects;
import java.util.stream.Stream;

public final class SongRecordTable {
    private static final RecordButton[] BUTTONS = RecordButton.values();
    private static final RecordPattern[] PATTERNS = RecordPattern.values();
    private static final int RECORD_COUNT = BUTTONS.length * PATTERNS.length;

    private final int songId;
    private final SongRecord[] records;

    public SongRecordTable(int songId) {
        this(songId, new SongRecord[RECORD_COUNT]);
    }

    public SongRecordTable(int songId, Iterable<Cell> cells) {
        SongRecord[] records = new SongRecord[RECORD_COUNT];

        for (Cell cell : cells) {
            records[indexOf(cell.button(), cell.pattern())] = Objects.requireNonNull(cell.record());
        }

        this(songId, records);
    }

    private SongRecordTable(int songId, SongRecord[] records) {
        this.songId = songId;
        this.records = records;
    }

    private static int indexOf(RecordButton button, RecordPattern pattern) {
        return button.getWeight() * PATTERNS.length + pattern.getWeight();
    }

    public int getSongId() {
        return songId;
    }

    public SongRecord getRecord(RecordButton button, RecordPattern pattern) {
        return Objects.requireNonNullElse(
                records[indexOf(button, pattern)],
                SongRecord.EMPTY_RECORD);
    }

    public SongRecordTable withRecord(
            RecordButton button,
            RecordPattern pattern,
            SongRecord record
    ) {
        int index = indexOf(button, pattern);
        SongRecord[] updatedRecords = records.clone();
        updatedRecords[index] = Objects.requireNonNull(record);

        return new SongRecordTable(songId, updatedRecords);
    }

    public SongRecordTable withRecords(Iterable<Cell> cells) {
        SongRecord[] updatedRecords = records.clone();
        for (Cell cell : cells) {
            int index = indexOf(cell.button(), cell.pattern());
            updatedRecords[index] = Objects.requireNonNull(cell.record());
        }

        return new SongRecordTable(songId, updatedRecords);
    }

    public Stream<Cell> recordStream() {
        return Stream.of(BUTTONS).mapMulti((button, emit) -> {
            for (RecordPattern pattern : PATTERNS) {
                SongRecord record = records[indexOf(button, pattern)];
                if (record != null) {
                    emit.accept(new Cell(button, pattern, record));
                }
            }
        });
    }

    public record Cell(RecordButton button, RecordPattern pattern, SongRecord record) {
    }
}
