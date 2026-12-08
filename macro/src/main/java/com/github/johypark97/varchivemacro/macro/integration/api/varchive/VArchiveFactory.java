package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.net.http.HttpClient;

public class VArchiveFactory {
    public static Gson createGson() {
        return new GsonBuilder().excludeFieldsWithoutExposeAnnotation()
                .registerTypeAdapter(Button.class, new Button.GsonSerializer())
                .registerTypeAdapter(Button.class, new Button.GsonDeserializer())
                .create();
    }

    public static HttpClient createHttpClient() {
        return HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
    }
}
