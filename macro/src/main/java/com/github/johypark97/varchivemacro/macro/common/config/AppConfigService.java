package com.github.johypark97.varchivemacro.macro.common.config;

import com.github.johypark97.varchivemacro.macro.common.config.dto.AppConfigDto;
import com.github.johypark97.varchivemacro.macro.common.config.model.AppConfig;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.UnaryOperator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AppConfigService {
    private static final Logger log = LoggerFactory.getLogger(AppConfigService.class);

    private final AppConfigStore appConfigStore;
    private final Gson gson;

    private final Path configFilePath;

    AppConfigService(AppConfigStore appConfigStore, Gson gson, Path configFilePath) {
        this.appConfigStore = Objects.requireNonNull(appConfigStore);
        this.gson = Objects.requireNonNull(gson);

        this.configFilePath = Objects.requireNonNull(configFilePath);
    }

    public AppConfig getConfig() {
        return appConfigStore.get();
    }

    public void setConfig(AppConfig config) {
        appConfigStore.set(config);
    }

    public void editConfig(UnaryOperator<AppConfig.Editor> editFunction) {
        appConfigStore.update(config -> editFunction.apply(config.edit()).commit());
    }

    public void load() throws IOException {
        try {
            appConfigStore.set(read());
        } catch (NoSuchFileException e) {
            log.info("Config file not found. Using default configuration.");
            appConfigStore.set(AppConfig.ofDefault());
        } catch (IOException e) {
            appConfigStore.set(AppConfig.ofDefault());
            throw e;
        }
    }

    public void save() throws IOException {
        AppConfig config = appConfigStore.get();

        if (config != null) {
            write(config);
        }
    }

    private AppConfig read() throws IOException {
        AppConfigDto dto;

        try (BufferedReader reader = Files.newBufferedReader(configFilePath)) {
            dto = gson.fromJson(reader, AppConfigDto.class);
        } catch (JsonParseException e) {
            throw new IOException(e);
        }

        if (dto == null) {
            throw new IOException("Failed to read config: JSON is invalid or empty.");
        }

        return AppConfigJsonMapper.toAppConfig(dto);
    }

    private void write(AppConfig config) throws IOException {
        AppConfigDto dto = AppConfigJsonMapper.toAppConfigDto(config);

        try (BufferedWriter writer = Files.newBufferedWriter(configFilePath)) {
            gson.toJson(dto, writer);
        } catch (JsonParseException e) {
            throw new IOException(e);
        }
    }
}
