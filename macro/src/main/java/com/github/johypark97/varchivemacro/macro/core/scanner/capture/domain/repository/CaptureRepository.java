package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Capture;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import java.util.List;
import java.util.Optional;

public interface CaptureRepository {
    boolean isEmpty();

    void deleteById(int id);

    void deleteAll();

    Capture add(CaptureImage captureImage);

    void addAll(Iterable<CaptureImage> captureImages);

    /**
     * Replaces an existing capture and returns the stored snapshot.
     *
     * @throws java.util.NoSuchElementException if the capture ID does not exist
     */
    Capture update(Capture capture);

    Optional<Capture> findById(int id);

    List<Capture> findAll();
}
