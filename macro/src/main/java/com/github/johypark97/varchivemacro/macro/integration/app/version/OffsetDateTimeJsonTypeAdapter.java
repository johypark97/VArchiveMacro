package com.github.johypark97.varchivemacro.macro.integration.app.version;

import com.github.johypark97.varchivemacro.macro.common.converter.OffsetDateTimeConverter;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;

public class OffsetDateTimeJsonTypeAdapter
        implements JsonSerializer<OffsetDateTime>, JsonDeserializer<OffsetDateTime> {
    @Override
    public JsonElement serialize(
            OffsetDateTime src,
            Type typeOfSrc,
            JsonSerializationContext context
    ) {
        return new JsonPrimitive(OffsetDateTimeConverter.format(src));
    }

    @Override
    public OffsetDateTime deserialize(
            JsonElement json,
            Type typeOfT,
            JsonDeserializationContext context
    ) throws JsonParseException {
        return OffsetDateTimeConverter.parse(json.getAsString());
    }
}
