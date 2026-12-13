package com.github.johypark97.varchivemacro.macro.integration.app.version;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.time.ZonedDateTime;

public final class VersionGsonFactory {
    private VersionGsonFactory() {
    }

    public static Gson create() {
        return new GsonBuilder().excludeFieldsWithoutExposeAnnotation()
                .registerTypeAdapter(ZonedDateTime.class, new ZonedDateTimeJsonTypeAdapter())
                .create();
    }
}
