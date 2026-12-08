package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Button;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Pattern;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecord;
import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model.SongRecordTable;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.fetch.FetchRecordJson;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.fetch.FetchSuccessJson;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.upload.UploadRequestJson;
import java.util.Objects;

public final class VArchiveRecordJsonMapper {
    private VArchiveRecordJsonMapper() {
    }

    public static SongRecordTable.Cell toRecordCell(
            FetchSuccessJson response,
            FetchRecordJson record
    ) {
        return new SongRecordTable.Cell(
                toDomainButton(response.button()),
                toDomainPattern(record.pattern()),
                new SongRecord(record.score(), record.maxCombo()));
    }

    public static UploadRequestJson toUploadRequest(String title, SongRecordTable.Cell cell) {
        Objects.requireNonNull(title);

        SongRecord record = cell.record();

        return new UploadRequestJson(
                title,
                null,
                null,
                toApiButton(cell.button()).toInt(),
                toApiPattern(cell.pattern()).getFullName(),
                record.rate(),
                record.maxCombo() ? 1 : 0);
    }

    private static Button toDomainButton(
            com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button button
    ) {
        return switch (button) {
            case B4 -> Button.B4;
            case B5 -> Button.B5;
            case B6 -> Button.B6;
            case B8 -> Button.B8;
        };
    }

    private static com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button toApiButton(
            Button button
    ) {
        return switch (button) {
            case B4 ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button.B4;
            case B5 ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button.B5;
            case B6 ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button.B6;
            case B8 ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button.B8;
        };
    }

    private static Pattern toDomainPattern(
            com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Pattern pattern
    ) {
        return switch (pattern) {
            case NM -> Pattern.NORMAL;
            case HD -> Pattern.HARD;
            case MX -> Pattern.MAXIMUM;
            case SC -> Pattern.SC;
        };
    }

    private static com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Pattern toApiPattern(
            Pattern pattern
    ) {
        return switch (pattern) {
            case NORMAL ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Pattern.NM;
            case HARD ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Pattern.HD;
            case MAXIMUM ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Pattern.MX;
            case SC ->
                    com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Pattern.SC;
        };
    }
}
