package com.github.johypark97.varchivemacro.macro.integration.provider;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.RecordGsonConfigurator;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.VArchiveGsonConfigurator;
import com.github.johypark97.varchivemacro.macro.integration.app.version.VersionGsonConfigurator;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public final class GsonFactory {
    public static Gson common() {
        GsonBuilder builder = base();

        RecordGsonConfigurator.configure(builder);
        VArchiveGsonConfigurator.configure(builder);
        VersionGsonConfigurator.configure(builder);

        return builder.create();
    }

    private static GsonBuilder base() {
        return new GsonBuilder().excludeFieldsWithoutExposeAnnotation();
    }
}
