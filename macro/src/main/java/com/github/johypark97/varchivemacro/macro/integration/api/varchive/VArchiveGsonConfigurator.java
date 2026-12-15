package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button;
import com.google.gson.GsonBuilder;

public final class VArchiveGsonConfigurator {
    private VArchiveGsonConfigurator() {
    }

    public static void configure(GsonBuilder builder) {
        builder.registerTypeAdapter(Button.class, new Button.GsonSerializer())
                .registerTypeAdapter(Button.class, new Button.GsonDeserializer());
    }
}
