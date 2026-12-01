package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.storage;

import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Button;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Pattern;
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

    private static ButtonJson fromButton(Button value) {
        return switch (value) {
            case B4 -> ButtonJson.B4;
            case B5 -> ButtonJson.B5;
            case B6 -> ButtonJson.B6;
            case B8 -> ButtonJson.B8;
        };
    }

    private static Button toButton(ButtonJson value) {
        return switch (value) {
            case B4 -> Button.B4;
            case B5 -> Button.B5;
            case B6 -> Button.B6;
            case B8 -> Button.B8;
        };
    }

    private static PatternJson fromPattern(Pattern value) {
        return switch (value) {
            case NORMAL -> PatternJson.NM;
            case HARD -> PatternJson.HD;
            case MAXIMUM -> PatternJson.MX;
            case SC -> PatternJson.SC;
        };
    }

    private static Pattern toPattern(PatternJson value) {
        return switch (value) {
            case NM -> Pattern.NORMAL;
            case HD -> Pattern.HARD;
            case MX -> Pattern.MAXIMUM;
            case SC -> Pattern.SC;
        };
    }
}
