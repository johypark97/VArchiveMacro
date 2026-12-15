package com.github.johypark97.varchivemacro.macro.integration.app.version;

import com.google.gson.GsonBuilder;
import java.time.OffsetDateTime;

public final class VersionGsonConfigurator {
    private VersionGsonConfigurator() {
    }

    public static void configure(GsonBuilder builder) {
        builder.registerTypeAdapter(OffsetDateTime.class, new OffsetDateTimeJsonTypeAdapter());
    }
}
