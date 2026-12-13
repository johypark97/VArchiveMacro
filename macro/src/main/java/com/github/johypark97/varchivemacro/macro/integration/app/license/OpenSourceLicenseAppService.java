package com.github.johypark97.varchivemacro.macro.integration.app.license;

import static com.github.johypark97.varchivemacro.macro.common.utility.ResourceUtil.readAllLines;

import com.github.johypark97.varchivemacro.macro.integration.app.license.json.LicenseJson;
import com.github.johypark97.varchivemacro.macro.integration.app.license.model.License;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OpenSourceLicenseAppService {
    private static final String BASE_PATH = "/licenses/";
    private static final String JSON_PATH = BASE_PATH + "licenses.json";

    private final Gson gson;

    public OpenSourceLicenseAppService(Gson gson) {
        this.gson = gson;
    }

    public Map<String, License> load() {
        Map<String, LicenseJson> licenseJsonByLibraryName = loadLicenseIndex();

        return loadLicenses(licenseJsonByLibraryName);
    }

    private Map<String, LicenseJson> loadLicenseIndex() {
        URL jsonUrl = getClass().getResource(JSON_PATH);
        if (jsonUrl == null) {
            throw new IllegalStateException("LicenseJson not found: " + JSON_PATH);
        }

        try (InputStream stream = jsonUrl.openStream()) {
            List<String> lines = readAllLines(stream);
            String joined = String.join("", lines);

            return gson.fromJson(joined, new LicenseJson.GsonTypeToken());
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read license index: " + JSON_PATH, e);
        }
    }

    private Map<String, License> loadLicenses(Map<String, LicenseJson> licenseJsonByLibraryName) {
        Map<String, License> licenseByLibraryName = new HashMap<>();
        for (Map.Entry<String, LicenseJson> entry : licenseJsonByLibraryName.entrySet()) {
            String libraryName = entry.getKey();
            LicenseJson licenseJson = entry.getValue();

            URL libraryUrl = getClass().getResource(BASE_PATH + licenseJson.path());
            if (libraryUrl == null) {
                throw new IllegalStateException("License file not found: " + licenseJson.path());
            }

            String licenseText;
            try (InputStream stream = libraryUrl.openStream()) {
                List<String> lineList = readAllLines(stream);
                licenseText = String.join(System.lineSeparator(), lineList);
            } catch (IOException e) {
                throw new UncheckedIOException(
                        "Failed to read license file: " + licenseJson.path(),
                        e);
            }

            License license =
                    new License(libraryName, licenseJson.owner(), licenseText, licenseJson.url());
            licenseByLibraryName.put(libraryName, license);
        }

        return Map.copyOf(licenseByLibraryName);
    }
}
