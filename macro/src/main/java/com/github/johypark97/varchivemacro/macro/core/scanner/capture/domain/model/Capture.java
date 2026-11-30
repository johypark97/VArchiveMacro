package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model;

import java.util.Objects;
import java.util.Optional;

public final class Capture {
    private final int captureId;
    private final CaptureImage captureImage;
    private final RegionData<String> title;
    private final CaptureRecords records;

    public Capture(int captureId, CaptureImage captureImage) {
        this(captureId, captureImage, null, null);
    }

    private Capture(
            int captureId,
            CaptureImage captureImage,
            RegionData<String> title,
            CaptureRecords records
    ) {
        this.captureId = captureId;
        this.captureImage = Objects.requireNonNull(captureImage);
        this.title = title;
        this.records = records;
    }

    public int getCaptureId() {
        return captureId;
    }

    public CaptureImage getCaptureImage() {
        return captureImage;
    }

    public Optional<RegionData<String>> getTitle() {
        return Optional.ofNullable(title);
    }

    public Optional<CaptureRecords> getRecords() {
        return Optional.ofNullable(records);
    }

    public Capture withTitle(RegionData<String> title) {
        return new Capture(captureId, captureImage, Objects.requireNonNull(title), records);
    }

    public Capture withRecords(CaptureRecords records) {
        return new Capture(captureId, captureImage, title, Objects.requireNonNull(records));
    }

    public boolean isAnalyzed() {
        return records != null;
    }
}
