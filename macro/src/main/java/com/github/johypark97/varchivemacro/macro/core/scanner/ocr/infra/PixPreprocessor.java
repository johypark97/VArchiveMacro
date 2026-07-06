package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra;

import com.github.johypark97.varchivemacro.macro.core.scanner.ocr.exception.PixError;

public class PixPreprocessor {
    private static final int[][] KERNEL33 = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};

    public static void thresholdWhite(PixImage pix) throws PixError {
        pix.convertRGBToLuminance();
        pix.thresholdToBinary(192);
    }

    public static void preprocessTitle(PixImage pix) throws PixError {
        preprocessTitle(pix, 2, 1, 1);
    }

    public static void preprocessTitle(PixImage pix, int dilation, float sx, float sy)
            throws PixError {
        thresholdWhite(pix);
        pix.invert();

        for (int i = 0; i < dilation; i++) {
            pix.dilate(1, 1, KERNEL33);
        }

        if (sx != 1 || sy != 1) {
            pix.scaleGeneral(sx, sy, 0, 1);
        }
    }

    public static void preprocessCell(PixImage pix) throws PixError {
        pix.convertRGBToLuminance();
        pix.gammaTRC(0.2f, 0, 255);
        pix.invert();
    }
}
