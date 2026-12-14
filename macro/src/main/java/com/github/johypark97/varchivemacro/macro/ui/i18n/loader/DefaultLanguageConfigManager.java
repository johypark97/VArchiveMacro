package com.github.johypark97.varchivemacro.macro.ui.i18n.loader;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class DefaultLanguageConfigManager implements LanguageConfigManager {
    private final Path path;

    public DefaultLanguageConfigManager(Path path) {
        this.path = path;
    }

    @Override
    public Locale load() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String languageTag = reader.readLine();
            return languageTag == null ? Locale.ROOT : Locale.forLanguageTag(languageTag);
        }
    }

    @Override
    public void save(Locale locale) throws IOException {
        Files.writeString(path, locale.toLanguageTag());
    }
}
