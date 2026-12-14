package com.github.johypark97.varchivemacro.macro.common.config.editor;

// This interface is not intended to be used as a functional interface.
@SuppressWarnings("PMD.ImplicitFunctionalInterface")
public interface Config<C extends Record & Config<C, E>, E extends ConfigEditor<C, E>> {
    E edit();
}
