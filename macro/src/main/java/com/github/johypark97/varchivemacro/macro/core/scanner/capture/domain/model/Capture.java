package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.util.Objects;
import java.util.Optional;

public class Capture {
    private final int id;
    private final CaptureImage captureImage;
    private CaptureRegion<String> title;
    private final CaptureRecord[] records = new CaptureRecord[16];
    private boolean analyzed;

    public Capture(int id, CaptureImage captureImage) {
        this.id = id;
        this.captureImage = Objects.requireNonNull(captureImage);
    }

    private static int toIndex(CaptureButton button, CapturePattern pattern) {
        return (button.getWeight() << 2) + pattern.getWeight();
    }

    public int getId() {
        return id;
    }

    public CaptureImage getCaptureImage() {
        return captureImage;
    }

    public Optional<CaptureRegion<String>> getTitle() {
        return Optional.ofNullable(title);
    }

    public void setTitle(CaptureRegion<String> title) {
        this.title = Objects.requireNonNull(title);
    }

    public Optional<CaptureRecord> getRecord(CaptureButton button, CapturePattern pattern) {
        Objects.requireNonNull(button);
        Objects.requireNonNull(pattern);

        return Optional.ofNullable(records[toIndex(button, pattern)]);
    }

    public void setRecord(CaptureButton button, CapturePattern pattern, CaptureRecord value) {
        Objects.requireNonNull(button);
        Objects.requireNonNull(pattern);
        Objects.requireNonNull(value);

        records[toIndex(button, pattern)] = value;
    }

    public void forEachRecord(CaptureRecordConsumer action) {
        Objects.requireNonNull(action);

        for (CaptureButton button : CaptureButton.values()) {
            for (CapturePattern pattern : CapturePattern.values()) {
                CaptureRecord record = records[toIndex(button, pattern)];
                if (record != null) {
                    action.accept(button, pattern, record);
                }
            }
        }
    }

    public boolean isAnalyzed() {
        return analyzed;
    }

    public void setAnalyzed(boolean analyzed) {
        this.analyzed = analyzed;
    }

    @FunctionalInterface
    public interface CaptureRecordConsumer {
        void accept(CaptureButton button, CapturePattern pattern, CaptureRecord record);
    }
}
