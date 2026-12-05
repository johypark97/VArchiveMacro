import com.github.johypark97.varchivemacro.macro.spi.LanguageProvider;
import com.github.johypark97.varchivemacro.macro.spi.LanguageProviderImpl;

module varchivemacro.macro {
    requires java.net.http;
    requires java.sql;

    requires varchivemacro.libcommon;
    requires varchivemacro.libdesktop;
    requires varchivemacro.libjfx;
    requires varchivemacro.libjfxhook;

    // javafx
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.swing;

    opens com.github.johypark97.varchivemacro.macro.ui.mvp.view to javafx.fxml;
    opens com.github.johypark97.varchivemacro.macro.ui.mvp.viewmodel to javafx.base;

    // libraries
    requires com.github.zafarkhaja.semver;
    requires com.google.common;
    requires com.google.gson;
    requires io.reactivex.rxjava3;
    requires org.slf4j;
    requires org.xerial.sqlitejdbc;

    // tesseract-platform
    requires org.bytedeco.javacpp.windows.x86_64;
    requires org.bytedeco.leptonica.windows.x86_64;
    requires org.bytedeco.tesseract.windows.x86_64;

    exports com.github.johypark97.varchivemacro.macro.common.config.storage.dto to com.google.gson;
    exports com.github.johypark97.varchivemacro.macro.integration.api.github.infra.model to com.google.gson;
    exports com.github.johypark97.varchivemacro.macro.common.license.infra.model to com.google.gson;
    exports com.github.johypark97.varchivemacro.macro.common.programdata.infra.model to com.google.gson;
    exports com.github.johypark97.varchivemacro.macro.core.scanner.record.infra.model to com.google.gson;
    exports com.github.johypark97.varchivemacro.macro.core.scanner.song.infra.model to com.google.gson;
    exports com.github.johypark97.varchivemacro.macro.libscanner to com.google.gson;

    // xml language resource bundle provider
    provides LanguageProvider with LanguageProviderImpl;
    uses LanguageProvider;

    // exports
    exports com.github.johypark97.varchivemacro.macro.ui.mvp.presenter to varchivemacro.libjfx;
    exports com.github.johypark97.varchivemacro.macro.ui.mvp.view to varchivemacro.libjfx;
    exports com.github.johypark97.varchivemacro.macro;
}
