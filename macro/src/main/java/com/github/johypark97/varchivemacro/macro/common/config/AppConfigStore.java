package com.github.johypark97.varchivemacro.macro.common.config;

import com.github.johypark97.varchivemacro.macro.common.config.model.AppConfig;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

final class AppConfigStore {
    private final AtomicReference<AppConfig> configReference = new AtomicReference<>();

    AppConfig get() {
        return configReference.get();
    }

    void set(AppConfig config) {
        configReference.set(Objects.requireNonNull(config));
    }

    void update(UnaryOperator<AppConfig> updateFunction) {
        configReference.updateAndGet(updateFunction);
    }
}
