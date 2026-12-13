package com.github.johypark97.varchivemacro.macro.integration.app.version;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Sha256FileHash {
    private static final String HASH_ALGORITHM = "SHA-256";

    public static String calculate(Path path) throws IOException {
        MessageDigest digest;
        try {
            digest = MessageDigest.getInstance(HASH_ALGORITHM);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

        try (DigestInputStream stream = new DigestInputStream(
                new BufferedInputStream(Files.newInputStream(path)), digest)) {
            stream.transferTo(OutputStream.nullOutputStream());
        }

        return HexFormat.of().formatHex(digest.digest());
    }
}
