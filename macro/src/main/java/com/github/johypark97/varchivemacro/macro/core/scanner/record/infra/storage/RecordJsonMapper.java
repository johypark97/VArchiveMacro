package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.RecordButton;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.RecordPattern;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecord;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecordTable;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model.ButtonJson;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model.PatternJson;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model.RecordJson;

final class RecordJsonMapper {
    private RecordJsonMapper() {
    }

    static RecordJson from(int songId, SongRecordTable.Cell cell) {
        SongRecord record = cell.record();
        return new RecordJson(
                songId,
                fromButton(cell.button()),
                fromPattern(cell.pattern()),
                record.rate(),
                record.maxCombo());
    }

    static SongRecordTable.Cell to(RecordJson record) {
        return new SongRecordTable.Cell(
                toButton(record.button()),
                toPattern(record.pattern()),
                new SongRecord(record.rate(), record.maxCombo()));
    }

    private static ButtonJson fromButton(RecordButton value) {
        return switch (value) {
            case B4 -> ButtonJson.B4;
            case B5 -> ButtonJson.B5;
            case B6 -> ButtonJson.B6;
            case B8 -> ButtonJson.B8;
        };
    }

    private static RecordButton toButton(ButtonJson value) {
        return switch (value) {
            case B4 -> RecordButton.B4;
            case B5 -> RecordButton.B5;
            case B6 -> RecordButton.B6;
            case B8 -> RecordButton.B8;
        };
    }

    private static PatternJson fromPattern(RecordPattern value) {
        return switch (value) {
            case NORMAL -> PatternJson.NM;
            case HARD -> PatternJson.HD;
            case MAXIMUM -> PatternJson.MX;
            case SC -> PatternJson.SC;
        };
    }

    private static RecordPattern toPattern(PatternJson value) {
        return switch (value) {
            case NM -> RecordPattern.NORMAL;
            case HD -> RecordPattern.HARD;
            case MX -> RecordPattern.MAXIMUM;
            case SC -> RecordPattern.SC;
        };
    }
}
