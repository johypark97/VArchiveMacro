package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra;

import java.util.Objects;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.tesseract.TessBaseAPI;

public class Tesseract implements AutoCloseable {
    private final TessBaseAPI tessBaseAPI;

    public Tesseract(String directory, String language) {
        tessBaseAPI = new TessBaseAPI();

        if (tessBaseAPI.Init(directory, language) != 0) {
            throw new TesseractInitializationException("Tesseract OCR initialization failed.");
        }
    }

    public synchronized String run(PixImage pixImage) {
        Objects.requireNonNull(pixImage);

        tessBaseAPI.SetImage(pixImage.getPixInstance());

        try (BytePointer outText = tessBaseAPI.GetUTF8Text()) {
            return outText.getString();
        }
    }

    public void setWhitelist(String whitelist) {
        tessBaseAPI.SetVariable("tessedit_char_whitelist", whitelist);
    }

    @Override
    public void close() {
        tessBaseAPI.End();
    }
}
