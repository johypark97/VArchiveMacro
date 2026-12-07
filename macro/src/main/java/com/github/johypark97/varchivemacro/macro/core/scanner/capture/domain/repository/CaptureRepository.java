package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception.CaptureException;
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
     * @throws CaptureException if the capture ID does not exist or the capture image differs from
     *                          the stored image
     */
    Capture update(Capture capture);

    Optional<Capture> findById(int id);

    List<Capture> findAll();
}
