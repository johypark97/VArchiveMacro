package com.github.johypark97.varchivemacro.macro.ui.i18n.loader;

import java.util.Locale;
import java.util.ResourceBundle;

// This interface is not intended to be used as a functional interface.
@SuppressWarnings("PMD.ImplicitFunctionalInterface")
public interface LanguageResourceBundleLoader {
    ResourceBundle load(Locale locale);
}
