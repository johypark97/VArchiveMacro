package com.github.johypark97.varchivemacro.macro.integration.context;

import com.github.johypark97.varchivemacro.macro.integration.app.license.OpenSourceLicenseService;
import com.github.johypark97.varchivemacro.macro.integration.app.license.OpenSourceLicenseStorageService;
import com.github.johypark97.varchivemacro.macro.integration.app.license.OpenSourceLicenseRepository;
import com.github.johypark97.varchivemacro.macro.integration.app.license.DefaultOpenSourceLicenseRepository;

public class OpenSourceLicenseContext implements Context {
    // repositories
    final OpenSourceLicenseRepository openSourceLicenseRepository =
            new DefaultOpenSourceLicenseRepository();

    // services
    public final OpenSourceLicenseService openSourceLicenseService =
            new OpenSourceLicenseService(openSourceLicenseRepository);
    public final OpenSourceLicenseStorageService openSourceLicenseStorageService =
            new OpenSourceLicenseStorageService(openSourceLicenseRepository);
}
