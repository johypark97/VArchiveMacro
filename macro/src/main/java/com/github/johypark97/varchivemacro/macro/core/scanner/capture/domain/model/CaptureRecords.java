package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.util.Objects;
import java.util.Optional;

public final class CaptureRecords {
    private static final CaptureButton[] BUTTONS = CaptureButton.values();
    private static final CapturePattern[] PATTERNS = CapturePattern.values();
    private static final int RECORD_COUNT = BUTTONS.length * PATTERNS.length;

    private final Record[] records;

    private CaptureRecords(Record[] records) {
        this.records = records;
    }

    public static Builder builder() {
        return new Builder();
    }

    private static int indexOf(CaptureButton button, CapturePattern pattern) {
        return button.getWeight() * PATTERNS.length + pattern.getWeight();
    }

    public Optional<Record> getRecord(CaptureButton button, CapturePattern pattern) {
        Objects.requireNonNull(button);
        Objects.requireNonNull(pattern);

        return Optional.ofNullable(records[indexOf(button, pattern)]);
    }

    public CaptureRecords withRecord(CaptureButton button, CapturePattern pattern, Record record) {
        int index = indexOf(button, pattern);
        Objects.requireNonNull(record);

        Record[] updatedRecords = records.clone();
        updatedRecords[index] = record;

        return new CaptureRecords(updatedRecords);
    }

    public void forEachRecords(CaptureRecordConsumer action) {
        Objects.requireNonNull(action);

        for (CaptureButton button : BUTTONS) {
            for (CapturePattern pattern : PATTERNS) {
                Record record = records[indexOf(button, pattern)];
                if (record != null) {
                    action.accept(button, pattern, record);
                }
            }
        }
    }

    @FunctionalInterface
    public interface CaptureRecordConsumer {
        void accept(CaptureButton button, CapturePattern pattern, Record record);
    }

    public static final class Builder {
        private final Record[] records = new Record[RECORD_COUNT];

        private Builder() {
        }

        public Builder setRecord(CaptureButton button, CapturePattern pattern, Record record) {
            records[indexOf(button, pattern)] = Objects.requireNonNull(record);
            return this;
        }

        public CaptureRecords build() {
            return new CaptureRecords(records.clone());
        }
    }
}
