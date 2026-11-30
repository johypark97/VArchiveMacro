package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception.CaptureErrorCode;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Capture;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.repository.CaptureRepository;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.factory.DiskCachedCaptureImageManager;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.model.DiskCachedCaptureImage;
import java.awt.image.RenderedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class DiskCachedCaptureRepository implements CaptureRepository {
    private final ConcurrentHashMap<Integer, Capture> captureById = new ConcurrentHashMap<>();
    private int nextId;

    private final DiskCachedCaptureImageManager manager;

    public DiskCachedCaptureRepository(DiskCachedCaptureImageManager manager) {
        this.manager = Objects.requireNonNull(manager);
    }

    @Override
    public boolean isEmpty() {
        return captureById.isEmpty();
    }

    @Override
    public void deleteById(int id) {
        captureById.remove(id);
    }

    @Override
    public synchronized void deleteAll() {
        captureById.clear();

        try {
            manager.deleteAll();
            nextId = 0;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public synchronized Capture add(CaptureImage captureImage) {
        int id = ++nextId;
        RenderedImage image = captureImage.get();

        DiskCachedCaptureImage diskCaptureImage;
        try {
            diskCaptureImage = manager.create(id, image);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        Capture capture = new Capture(id, diskCaptureImage);
        captureById.put(id, capture);
        return capture;
    }

    @Override
    public void addAll(Iterable<CaptureImage> captureImages) {
        captureImages.forEach(this::add);
    }

    @Override
    public Capture update(Capture capture) {
        int captureId = capture.getCaptureId();

        Capture updatedCapture = captureById.computeIfPresent(
                captureId, (_, current) -> {
                    if (current.getCaptureImage() != capture.getCaptureImage()) {
                        throw new IllegalArgumentException(
                                "Capture image does not match for id: " + captureId);
                    }

                    return capture;
                });

        if (updatedCapture == null) {
            throw CaptureErrorCode.CAPTURE_NOT_FOUND.exception(captureId);
        }

        return updatedCapture;
    }

    @Override
    public Optional<Capture> findById(int id) {
        return Optional.ofNullable(captureById.get(id));
    }

    @Override
    public List<Capture> findAll() {
        return List.copyOf(captureById.values());
    }
}
