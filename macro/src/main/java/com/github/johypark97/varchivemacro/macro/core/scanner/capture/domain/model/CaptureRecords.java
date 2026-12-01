package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Button;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.ButtonPatternIndex;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Pattern;
import java.util.Objects;
import java.util.Optional;

public final class CaptureRecords {
    private static final Button[] BUTTONS = Button.values();
    private static final Pattern[] PATTERNS = Pattern.values();

    private final Record[] records;

    private CaptureRecords(Record[] records) {
        this.records = records;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Optional<Record> getRecord(Button button, Pattern pattern) {
        Objects.requireNonNull(button);
        Objects.requireNonNull(pattern);

        return Optional.ofNullable(records[ButtonPatternIndex.indexOf(button, pattern)]);
    }

    public CaptureRecords withRecord(Button button, Pattern pattern, Record record) {
        int index = ButtonPatternIndex.indexOf(button, pattern);
        Objects.requireNonNull(record);

        Record[] updatedRecords = records.clone();
        updatedRecords[index] = record;

        return new CaptureRecords(updatedRecords);
    }

    public void forEachRecords(CaptureRecordConsumer action) {
        Objects.requireNonNull(action);

        for (Button button : BUTTONS) {
            for (Pattern pattern : PATTERNS) {
                Record record = records[ButtonPatternIndex.indexOf(button, pattern)];
                if (record != null) {
                    action.accept(button, pattern, record);
                }
            }
        }
    }

    @FunctionalInterface
    public interface CaptureRecordConsumer {
        void accept(Button button, Pattern pattern, Record record);
    }

    public static final class Builder {
        private final Record[] records = new Record[ButtonPatternIndex.SLOT_COUNT];

        private Builder() {
        }

        public Builder setRecord(Button button, Pattern pattern, Record record) {
            records[ButtonPatternIndex.indexOf(button, pattern)] = Objects.requireNonNull(record);
            return this;
        }

        public CaptureRecords build() {
            return new CaptureRecords(records.clone());
        }
    }
}
