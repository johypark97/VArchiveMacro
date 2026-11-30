package com.github.johypark97.varchivemacro.macro.core.scanner.capture.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.capturer.ScreenCapturer;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception.CaptureErrorCode;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Capture;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureRecords;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.RegionData;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.repository.CaptureRepository;
import java.util.List;
import java.util.Objects;

public class CaptureService {
    private final CaptureRepository captureRepository;

    private ScreenCapturer screenCapturer;

    public CaptureService(CaptureRepository captureRepository) {
        this.captureRepository = Objects.requireNonNull(captureRepository);
    }

    public ScreenCapturer getScreenCapturer() {
        return screenCapturer;
    }

    public void setScreenCapturer(ScreenCapturer screenCapturer) {
        this.screenCapturer = Objects.requireNonNull(screenCapturer);
    }

    public CaptureImage captureScreen() {
        return screenCapturer.capture();
    }

    public boolean hasCaptures() {
        return captureRepository.isEmpty();
    }

    /**
     * Ends the current capture session. Finish its work and release its image references first.
     */
    public void clearAllCaptures() {
        captureRepository.deleteAll();
    }

    public Capture addCaptureImage(CaptureImage captureImage) {
        return captureRepository.add(Objects.requireNonNull(captureImage));
    }

    public Capture getCapture(int captureId) {
        return captureRepository.findById(captureId)
                .orElseThrow(() -> CaptureErrorCode.CAPTURE_NOT_FOUND.exception(captureId));
    }

    public List<Capture> listAllCaptures() {
        return captureRepository.findAll();
    }

    public Capture registerTitle(int captureId, RegionData<String> title) {
        Objects.requireNonNull(title);

        Capture capture = getCapture(captureId).withTitle(title);
        return captureRepository.update(capture);
    }

    public Capture completeRecordAnalysis(int captureId, CaptureRecords records) {
        Objects.requireNonNull(records);

        Capture capture = getCapture(captureId).withRecords(records);
        return captureRepository.update(capture);
    }
}
