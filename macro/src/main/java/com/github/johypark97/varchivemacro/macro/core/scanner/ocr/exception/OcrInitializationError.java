package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.exception;

import java.io.Serial;

public class OcrInitializationError extends RuntimeException {
    @Serial
    private static final long serialVersionUID = -6841398364086744706L;

    public OcrInitializationError(String message) {
        super(message);
    }
}
