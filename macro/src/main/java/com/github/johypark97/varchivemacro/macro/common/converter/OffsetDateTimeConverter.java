package com.github.johypark97.varchivemacro.macro.common.converter;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class OffsetDateTimeConverter {
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm Z"); // RFC 822

    public static String format(OffsetDateTime offsetDateTime) {
        return formatter.format(offsetDateTime);
    }

    public static OffsetDateTime parse(String string) {
        return OffsetDateTime.parse(string, formatter);
    }
}
