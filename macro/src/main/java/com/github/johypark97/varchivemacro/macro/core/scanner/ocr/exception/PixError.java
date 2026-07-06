package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.exception;

import java.io.Serial;

public class PixError extends RuntimeException {
    @Serial
    private static final long serialVersionUID = -7233163665094453999L;

    public PixError(String message) {
        super(message);
    }
}
