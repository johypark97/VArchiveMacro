package com.github.johypark97.varchivemacro.macro.core.scanner.ocr.infra;

public class PixPreprocessor {
    private static final int[][] KERNEL33 = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};

    public static void thresholdWhite(PixImage pix) {
        pix.convertRGBToLuminance();
        pix.thresholdToBinary(192);
    }

    public static void preprocessTitle(PixImage pix) {
        preprocessTitle(pix, 2, 1, 1);
    }

    public static void preprocessTitle(PixImage pix, int dilation, float sx, float sy) {
        thresholdWhite(pix);
        pix.invert();

        for (int i = 0; i < dilation; i++) {
            pix.dilate(1, 1, KERNEL33);
        }

        if (sx != 1 || sy != 1) {
            pix.scaleGeneral(sx, sy, 0, 1);
        }
    }

    public static void preprocessCell(PixImage pix) {
        pix.convertRGBToLuminance();
        pix.gammaTRC(0.2f, 0, 255);
        pix.invert();
    }
}
