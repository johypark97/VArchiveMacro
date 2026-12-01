package com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public enum ButtonJson {
    B4(4),
    B5(5),
    B6(6),
    B8(8);

    private final int value;

    ButtonJson(int value) {
        this.value = value;
    }

    public int toInt() {
        return value;
    }

    public static class GsonSerializer implements JsonSerializer<ButtonJson> {
        @Override
        public JsonElement serialize(
                ButtonJson src,
                Type typeOfSrc,
                JsonSerializationContext context
        ) {
            return new JsonPrimitive(src.toInt());
        }
    }

    public static class GsonDeserializer implements JsonDeserializer<ButtonJson> {
        @Override
        public ButtonJson deserialize(
                JsonElement json,
                Type typeOfT,
                JsonDeserializationContext context
        ) throws JsonParseException {
            int value = json.getAsInt();

            return switch (value) {
                case 4 -> ButtonJson.B4;
                case 5 -> ButtonJson.B5;
                case 6 -> ButtonJson.B6;
                case 8 -> ButtonJson.B8;
                default -> throw RecordJsonErrorCode.INVALID_BUTTON_VALUE.exception(value);
            };
        }
    }
}
