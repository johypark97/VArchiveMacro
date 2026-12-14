package com.github.johypark97.varchivemacro.macro.common.config;

import com.github.johypark97.varchivemacro.macro.common.config.dto.AppConfigDto;
import com.github.johypark97.varchivemacro.macro.common.config.dto.MacroClientModeDto;
import com.github.johypark97.varchivemacro.macro.common.config.dto.MacroConfigDto;
import com.github.johypark97.varchivemacro.macro.common.config.dto.ProgramConfigDto;
import com.github.johypark97.varchivemacro.macro.common.config.dto.ScannerConfigDto;
import com.github.johypark97.varchivemacro.macro.common.config.dto.ShortcutKey;
import com.github.johypark97.varchivemacro.macro.common.config.model.AppConfig;
import com.github.johypark97.varchivemacro.macro.common.config.model.InputKeyCombination;
import com.github.johypark97.varchivemacro.macro.common.config.model.MacroClientMode;
import com.github.johypark97.varchivemacro.macro.common.config.model.MacroConfig;
import com.github.johypark97.varchivemacro.macro.common.config.model.ProgramConfig;
import com.github.johypark97.varchivemacro.macro.common.config.model.ScannerConfig;

final class AppConfigJsonMapper {
    private AppConfigJsonMapper() {
    }

    static AppConfigDto toAppConfigDto(AppConfig model) {
        AppConfigDto dto = new AppConfigDto();

        dto.macroConfig = toMacroConfigDto(model.macroConfig());
        dto.scannerConfig = toScannerConfigDto(model.scannerConfig());
        dto.programConfig = toProgramConfigDto(model.programConfig());

        return dto;
    }

    static AppConfig toAppConfig(AppConfigDto dto) {
        return new AppConfig(
                toMacroConfig(dto.macroConfig),
                toScannerConfig(dto.scannerConfig),
                toProgramConfig(dto.programConfig));
    }

    static MacroConfigDto toMacroConfigDto(MacroConfig model) {
        MacroConfigDto dto = new MacroConfigDto();

        dto.startDownKey = toShortcutKey(model.startDownKey().value());
        dto.startUpKey = toShortcutKey(model.startUpKey().value());
        dto.stopKey = toShortcutKey(model.stopKey().value());
        dto.uploadKey = toShortcutKey(model.uploadKey().value());
        dto.clientMode = toMacroClientModeDto(model.clientMode().value());
        dto.count = model.count().value();
        dto.keyHoldTime = model.keyHoldTime().value();
        dto.postCaptureDelay = model.postCaptureDelay().value();
        dto.songSwitchingTime = model.songSwitchingTime().value();

        return dto;
    }

    static MacroConfig toMacroConfig(MacroConfigDto dto) {
        return MacroConfig.editDefault()
                .setStartDownKey(toInputKeyCombination(dto.startDownKey))
                .setStartUpKey(toInputKeyCombination(dto.startUpKey))
                .setStopKey(toInputKeyCombination(dto.stopKey))
                .setUploadKey(toInputKeyCombination(dto.uploadKey))
                .setClientMode(toMacroClientMode(dto.clientMode))
                .setCount(dto.count)
                .setKeyHoldTime(dto.keyHoldTime)
                .setPostCaptureDelay(dto.postCaptureDelay)
                .setSongSwitchingTime(dto.songSwitchingTime)
                .commit();
    }

    static ProgramConfigDto toProgramConfigDto(ProgramConfig model) {
        ProgramConfigDto dto = new ProgramConfigDto();

        dto.prereleaseNotification = model.prereleaseNotification().value();
        dto.useSystemProxy = model.useSystemProxy().value();
        dto.useSystemCertificateStore = model.useSystemCertificateStore().value();

        return dto;
    }

    static ProgramConfig toProgramConfig(ProgramConfigDto dto) {
        return ProgramConfig.editDefault()
                .setPrereleaseNotification(dto.prereleaseNotification)
                .setUseSystemProxy(dto.useSystemProxy)
                .setUseSystemCertificateStore(dto.useSystemCertificateStore)
                .commit();
    }

    static ScannerConfigDto toScannerConfigDto(ScannerConfig model) {
        ScannerConfigDto dto = new ScannerConfigDto();

        dto.startKey = toShortcutKey(model.startKey().value());
        dto.stopKey = toShortcutKey(model.stopKey().value());
        dto.selectedCategory = model.selectedCategory().value();
        dto.accountFile = model.accountFile().value();
        dto.cacheDirectory = model.cacheDirectory().value();
        dto.autoAnalysis = model.autoAnalysis().value();
        dto.analyzerThreadCount = model.analyzerThreadCount().value();
        dto.captureDelay = model.captureDelay().value();
        dto.keyHoldTime = model.keyHoldTime().value();

        return dto;
    }

    static ScannerConfig toScannerConfig(ScannerConfigDto dto) {
        return ScannerConfig.editDefault()
                .setStartKey(toInputKeyCombination(dto.startKey))
                .setStopKey(toInputKeyCombination(dto.stopKey))
                .setSelectedCategory(dto.selectedCategory)
                .setAccountFile(dto.accountFile)
                .setCacheDirectory(dto.cacheDirectory)
                .setAutoAnalysis(dto.autoAnalysis)
                .setAnalyzerThreadCount(dto.analyzerThreadCount)
                .setCaptureDelay(dto.captureDelay)
                .setKeyHoldTime(dto.keyHoldTime)
                .commit();
    }

    static MacroClientModeDto toMacroClientModeDto(MacroClientMode model) {
        return switch (model) {
            case AT_ONCE -> MacroClientModeDto.AT_ONCE;
            case SEPARATELY -> MacroClientModeDto.SEPARATELY;
        };
    }

    static MacroClientMode toMacroClientMode(MacroClientModeDto dto) {
        return switch (dto) {
            case AT_ONCE -> MacroClientMode.AT_ONCE;
            case SEPARATELY -> MacroClientMode.SEPARATELY;
        };
    }

    static ShortcutKey toShortcutKey(InputKeyCombination model) {
        ShortcutKey dto = new ShortcutKey();

        dto.key = model.key();
        dto.ctrl = model.ctrl();
        dto.alt = model.alt();
        dto.shift = model.shift();

        return dto;
    }

    static InputKeyCombination toInputKeyCombination(ShortcutKey dto) {
        return new InputKeyCombination(dto.key, dto.ctrl, dto.alt, dto.shift);
    }
}
