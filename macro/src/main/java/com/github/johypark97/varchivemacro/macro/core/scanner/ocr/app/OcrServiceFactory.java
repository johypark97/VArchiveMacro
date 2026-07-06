package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra.Tesseract;
import java.util.function.Supplier;

public class OcrServiceFactory implements Supplier<OcrService> {
    private final String directory;
    private final String language;

    public OcrServiceFactory(String directory, String language) {
        this.directory = directory;
        this.language = language;
    }

    @Override
    public OcrService get() {
        return new OcrService(new Tesseract(directory, language));
    }
}
