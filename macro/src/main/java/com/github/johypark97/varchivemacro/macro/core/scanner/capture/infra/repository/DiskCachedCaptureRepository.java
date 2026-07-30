package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Capture;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.repository.CaptureRepository;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.factory.DiskCachedCaptureImageManager;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.model.DiskCachedCaptureImage;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class DiskCachedCaptureRepository implements CaptureRepository {
    private final AtomicInteger nextId = new AtomicInteger();
    private final Map<Integer, Capture> map = new ConcurrentHashMap<>();

    private final DiskCachedCaptureImageManager manager;

    public DiskCachedCaptureRepository(DiskCachedCaptureImageManager manager) {
        this.manager = Objects.requireNonNull(manager);
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public void deleteAll() {
        map.clear();
        nextId.set(0);

        try {
            manager.deleteAll();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void deleteById(int id) {
        map.remove(id);
    }

    @Override
    public void addAll(Iterable<CaptureImage> iterable) {
        iterable.forEach(this::add);
    }

    @Override
    public Capture add(CaptureImage captureImage) {
        int id = nextId.incrementAndGet();
        BufferedImage bufferedImage = captureImage.get();

        DiskCachedCaptureImage diskCaptureImage;
        try {
            diskCaptureImage = manager.create(id, bufferedImage);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        return map.computeIfAbsent(id, x -> new Capture(x, diskCaptureImage));
    }

    @Override
    public List<Capture> findAll() {
        return List.copyOf(map.values());
    }

    @Override
    public Optional<Capture> findById(int id) {
        return Optional.ofNullable(map.get(id));
    }
}
