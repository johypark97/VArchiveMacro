package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.repository;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Capture;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.CaptureImage;
import java.util.List;
import java.util.Optional;

public interface CaptureRepository {
    boolean isEmpty();

    void deleteAll();

    void deleteById(int id);

    void addAll(Iterable<CaptureImage> iterable);

    Capture add(CaptureImage captureImage);

    List<Capture> findAll();

    Optional<Capture> findById(int id);

}
