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
        if (dto == null) {
            return MacroConfig.ofDefault();
        }

        return MacroConfig.editDefault()
                .setStartDownKeyIfPresent(toInputKeyCombination(dto.startDownKey))
                .setStartUpKeyIfPresent(toInputKeyCombination(dto.startUpKey))
                .setStopKeyIfPresent(toInputKeyCombination(dto.stopKey))
                .setUploadKeyIfPresent(toInputKeyCombination(dto.uploadKey))
                .setClientModeIfPresent(toMacroClientMode(dto.clientMode))
                .setCountIfPresent(dto.count)
                .setKeyHoldTimeIfPresent(dto.keyHoldTime)
                .setPostCaptureDelayIfPresent(dto.postCaptureDelay)
                .setSongSwitchingTimeIfPresent(dto.songSwitchingTime)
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
        if (dto == null) {
            return ProgramConfig.ofDefault();
        }

        return ProgramConfig.editDefault()
                .setPrereleaseNotificationIfPresent(dto.prereleaseNotification)
                .setUseSystemProxyIfPresent(dto.useSystemProxy)
                .setUseSystemCertificateStoreIfPresent(dto.useSystemCertificateStore)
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
        if (dto == null) {
            return ScannerConfig.ofDefault();
        }

        return ScannerConfig.editDefault()
                .setStartKeyIfPresent(toInputKeyCombination(dto.startKey))
                .setStopKeyIfPresent(toInputKeyCombination(dto.stopKey))
                .setSelectedCategoryIfPresent(dto.selectedCategory)
                .setAccountFileIfPresent(dto.accountFile)
                .setCacheDirectoryIfPresent(dto.cacheDirectory)
                .setAutoAnalysisIfPresent(dto.autoAnalysis)
                .setAnalyzerThreadCountIfPresent(dto.analyzerThreadCount)
                .setCaptureDelayIfPresent(dto.captureDelay)
                .setKeyHoldTimeIfPresent(dto.keyHoldTime)
                .commit();
    }

    static MacroClientModeDto toMacroClientModeDto(MacroClientMode model) {
        return switch (model) {
            case AT_ONCE -> MacroClientModeDto.AT_ONCE;
            case SEPARATELY -> MacroClientModeDto.SEPARATELY;
        };
    }

    static MacroClientMode toMacroClientMode(MacroClientModeDto dto) {
        if (dto == null) {
            return null;
        }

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
        if (dto == null || dto.key == null) {
            return null;
        }

        return new InputKeyCombination(dto.key, dto.ctrl, dto.alt, dto.shift);
    }
}
