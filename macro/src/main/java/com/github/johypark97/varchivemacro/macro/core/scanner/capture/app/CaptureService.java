package com.github.johypark97.varchivemacro.macro.core.scanner.capture.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.capturer.ScreenCapturer;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Capture;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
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

    public boolean isEmpty() {
        return captureRepository.isEmpty();
    }

    public Capture addCaptureImage(CaptureImage captureImage) {
        return captureRepository.add(Objects.requireNonNull(captureImage));
    }

    public void deleteAllCaptures() {
        captureRepository.deleteAll();
    }

    public Capture getCaptureById(int id) {
        return captureRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Capture not found for id: " + id));
    }

    public List<Capture> getAllCaptures() {
        return captureRepository.findAll();
    }
}
