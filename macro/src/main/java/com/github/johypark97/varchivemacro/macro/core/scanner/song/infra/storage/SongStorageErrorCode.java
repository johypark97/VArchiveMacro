package com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.storage;

enum SongStorageErrorCode {
    CATEGORY_NOT_FOUND("Category not found: %s (pack: %s)"),
    PACK_NOT_FOUND("Pack not found: %s (songId: %s)");

    private final String message;

    SongStorageErrorCode(String message) {
        this.message = message;
    }

    IllegalStateException exception(String name, Object reference) {
        return new IllegalStateException(message.formatted(name, reference));
    }
}
