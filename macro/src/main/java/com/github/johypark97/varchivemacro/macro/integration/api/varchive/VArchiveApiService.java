package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.account.Account;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.exception.VArchiveApiErrorCode;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.fetch.FetchFailureJson;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.fetch.FetchSuccessJson;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.upload.UploadFailureJson;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.upload.UploadRequestJson;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.upload.UploadSuccessJson;
import com.google.gson.Gson;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class VArchiveApiService {
    private final HttpClient httpClient;
    private final VArchiveApiRequestCreator vArchiveApiRequestCreator;
    private final Gson gson;

    public VArchiveApiService(
            HttpClient httpClient,
            VArchiveApiRequestCreator vArchiveApiRequestCreator,
            Gson gson
    ) {
        this.httpClient = httpClient;
        this.vArchiveApiRequestCreator = vArchiveApiRequestCreator;
        this.gson = gson;
    }

    public FetchSuccessJson fetch(String djName, Button button)
            throws IOException, InterruptedException {
        HttpRequest request = vArchiveApiRequestCreator.createRecordFetchRequest(djName, button);

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        int statusCode = response.statusCode();
        return switch (statusCode) {
            case 200 -> gson.fromJson(response.body(), FetchSuccessJson.class);
            case 400, 404, 500 -> {
                FetchFailureJson failure = gson.fromJson(response.body(), FetchFailureJson.class);
                throw VArchiveApiErrorCode.API_ERROR_RESPONSE.exception(
                        statusCode,
                        failure.message());
            }
            default -> throw VArchiveApiErrorCode.UNEXPECTED_HTTP_STATUS.exception(statusCode);
        };
    }

    public boolean upload(Account account, UploadRequestJson record)
            throws IOException, InterruptedException {
        String data = gson.toJson(record);
        HttpRequest request = vArchiveApiRequestCreator.createRecordUploadRequest(account, data);

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        int statusCode = response.statusCode();
        return switch (statusCode) {
            case 200 -> {
                UploadSuccessJson success = gson.fromJson(response.body(), UploadSuccessJson.class);
                yield success.update();
            }
            case 400, 404, 500 -> {
                UploadFailureJson failure = gson.fromJson(response.body(), UploadFailureJson.class);
                throw VArchiveApiErrorCode.API_ERROR_RESPONSE.exception(
                        statusCode,
                        failure.message());
            }
            default -> throw VArchiveApiErrorCode.UNEXPECTED_HTTP_STATUS.exception(statusCode);
        };
    }
}
