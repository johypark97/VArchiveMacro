package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import java.net.http.HttpClient;

public final class VArchiveFactory {
    private VArchiveFactory() {
    }

    public static HttpClient createHttpClient() {
        return HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
    }
}
