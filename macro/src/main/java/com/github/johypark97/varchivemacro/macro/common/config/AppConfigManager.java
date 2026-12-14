package com.github.johypark97.varchivemacro.macro.common.config;

import com.github.johypark97.varchivemacro.macro.common.config.exception.ConfigErrorCode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum AppConfigManager {
    INSTANCE; // Singleton

    private static final Logger log = LoggerFactory.getLogger(AppConfigManager.class);

    private static final Path CONFIG_FILE_PATH = Path.of("config.json");

    private volatile boolean initialized;
    private Exception initializationException;

    private AppConfigService appConfigService;

    public synchronized void initialize() {
        if (initialized) {
            throw ConfigErrorCode.ALREADY_INITIALIZED.exception();
        }

        Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation()
                .disableHtmlEscaping()
                .serializeNulls()
                .setPrettyPrinting()
                .create();
        appConfigService = new AppConfigService(new AppConfigStore(), gson, CONFIG_FILE_PATH);

        try {
            appConfigService.load();
        } catch (IOException e) {
            log.atError().setCause(e).log("Failed to load config file.");
            initializationException = e;
        }

        initialized = true;
    }

    public Optional<Exception> getInitializationException() {
        checkInitialization();

        return Optional.ofNullable(initializationException);
    }

    public AppConfigService getAppConfigService() {
        checkInitialization();

        return appConfigService;
    }

    private void checkInitialization() {
        if (!initialized) {
            throw ConfigErrorCode.NOT_INITIALIZED.exception();
        }
    }
}
