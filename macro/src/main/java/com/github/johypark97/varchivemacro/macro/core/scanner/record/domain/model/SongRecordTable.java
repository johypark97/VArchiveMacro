package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model;

import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Button;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.ButtonPatternIndex;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Pattern;
import java.util.Objects;
import java.util.stream.Stream;

public final class SongRecordTable {
    private static final Button[] BUTTONS = Button.values();
    private static final Pattern[] PATTERNS = Pattern.values();

    private final int songId;
    private final SongRecord[] records;

    public SongRecordTable(int songId) {
        this(songId, new SongRecord[ButtonPatternIndex.SLOT_COUNT]);
    }

    public SongRecordTable(int songId, Iterable<Cell> cells) {
        SongRecord[] records = new SongRecord[ButtonPatternIndex.SLOT_COUNT];

        for (Cell cell : cells) {
            int index = ButtonPatternIndex.indexOf(cell.button(), cell.pattern());
            records[index] = Objects.requireNonNull(cell.record());
        }

        this(songId, records);
    }

    private SongRecordTable(int songId, SongRecord[] records) {
        this.songId = songId;
        this.records = records;
    }

    public int getSongId() {
        return songId;
    }

    public SongRecord getRecord(Button button, Pattern pattern) {
        return Objects.requireNonNullElse(
                records[ButtonPatternIndex.indexOf(button, pattern)],
                SongRecord.EMPTY_RECORD);
    }

    public SongRecordTable withRecord(Button button, Pattern pattern, SongRecord record) {
        int index = ButtonPatternIndex.indexOf(button, pattern);
        SongRecord[] updatedRecords = records.clone();
        updatedRecords[index] = Objects.requireNonNull(record);

        return new SongRecordTable(songId, updatedRecords);
    }

    public SongRecordTable withRecords(Iterable<Cell> cells) {
        SongRecord[] updatedRecords = records.clone();
        for (Cell cell : cells) {
            int index = ButtonPatternIndex.indexOf(cell.button(), cell.pattern());
            updatedRecords[index] = Objects.requireNonNull(cell.record());
        }

        return new SongRecordTable(songId, updatedRecords);
    }

    public Stream<Cell> recordStream() {
        return Stream.of(BUTTONS).mapMulti((button, emit) -> {
            for (Pattern pattern : PATTERNS) {
                SongRecord record = records[ButtonPatternIndex.indexOf(button, pattern)];
                if (record != null) {
                    emit.accept(new Cell(button, pattern, record));
                }
            }
        });
    }

    public record Cell(Button button, Pattern pattern, SongRecord record) {
    }
}
