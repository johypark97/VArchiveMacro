package com.github.johypark97.varchivemacro.macro.integration.api.varchive;

import com.github.johypark97.varchivemacro.macro.integration.api.varchive.account.Account;
import com.github.johypark97.varchivemacro.macro.integration.api.varchive.json.Button;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.Objects;

public class VArchiveApiRequestCreator {
    private VArchiveApiUriCreator vArchiveApiUriCreator;

    public VArchiveApiRequestCreator(VArchiveApiUriCreator vArchiveApiUriCreator) {
        setApiUriCreator(vArchiveApiUriCreator);
    }

    public final void setApiUriCreator(VArchiveApiUriCreator vArchiveApiUriCreator) {
        this.vArchiveApiUriCreator = Objects.requireNonNull(vArchiveApiUriCreator);
    }

    public HttpRequest createRecordFetchRequest(String djName, Button button) {
        URI uri = vArchiveApiUriCreator.createRecordFetchUri(djName, button);

        return createBuilder(uri).GET().build();
    }

    public HttpRequest createRecordUploadRequest(Account account, String data) {
        URI uri = vArchiveApiUriCreator.createRecordUploadUri(account);

        return createBuilder(uri).headers("Authorization", account.token().toString())
                .POST(HttpRequest.BodyPublishers.ofString(data))
                .build();
    }

    private HttpRequest.Builder createBuilder(URI uri) {
        return HttpRequest.newBuilder(uri).headers("Content-Type", "application/json");
    }
}
