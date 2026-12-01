package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model;

import com.google.gson.JsonParseException;
import java.io.Serial;

public class RecordJsonException extends JsonParseException {
    @Serial
    private static final long serialVersionUID = -5986325925770181148L;

    private final RecordJsonErrorCode errorCode;

    RecordJsonException(RecordJsonErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public RecordJsonErrorCode getErrorCode() {
        return errorCode;
    }
}
