package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.app;

import com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra.PixImage;
import com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra.Tesseract;
import com.github.johypark97.varchivemacro.macro.core.scanner.ocr.model.PngImage;

public class OcrService implements AutoCloseable {
    private final Tesseract tesseract;

    public OcrService(Tesseract tesseract) {
        this.tesseract = tesseract;
    }

    public String run(PngImage pngImage) {
        return tesseract.run(PixImage.from(pngImage.data()));
    }

    @Override
    public void close() throws Exception {
        tesseract.close();
    }
}
