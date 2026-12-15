package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model.ButtonJson;
import com.google.gson.GsonBuilder;

public final class RecordGsonConfigurator {
    private RecordGsonConfigurator() {
    }

    public static void configure(GsonBuilder builder) {
        builder.registerTypeAdapter(ButtonJson.class, new ButtonJson.GsonSerializer())
                .registerTypeAdapter(ButtonJson.class, new ButtonJson.GsonDeserializer());
    }
}
