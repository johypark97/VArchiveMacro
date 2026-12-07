package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra;

import java.io.Serial;

public class TesseractInitializationException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = -6841398364086744706L;

    public TesseractInitializationException(String message) {
        super(message);
    }
}
