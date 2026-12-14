package com.github.johypark97.varchivemacro.macro.common.config.editor;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.RecordComponent;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public abstract class ConfigEditor<C extends Record & Config<C, E>, E extends ConfigEditor<C, E>> {
    public abstract C commit();

    protected void copyFrom(C config) {
        Objects.requireNonNull(config);

        Map<String, Field> editorFieldByConfigFieldName = new HashMap<>();
        for (Field editorField : this.getClass().getDeclaredFields()) {
            ConfigField annotation = editorField.getAnnotation(ConfigField.class);
            if (annotation == null) {
                continue;
            }

            String mappedConfigFieldName =
                    annotation.value().isEmpty() ? editorField.getName() : annotation.value();
            editorFieldByConfigFieldName.put(mappedConfigFieldName, editorField);
        }

        for (RecordComponent configComponent : config.getClass().getRecordComponents()) {
            String configFieldName = configComponent.getName();

            Field editorField = editorFieldByConfigFieldName.remove(configFieldName);
            if (editorField == null) {
                throw new IllegalStateException(
                        "No matching editor field for config field: " + configFieldName);
            }

            try {
                Object configValue = configComponent.getAccessor().invoke(config);
                editorField.setAccessible(true); // NOPMD
                editorField.set(this, configValue);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(
                        "Failed to copy config field: " + configFieldName,
                        e);
            }
        }

        if (!editorFieldByConfigFieldName.isEmpty()) {
            throw new IllegalStateException(
                    "Unmatched editor fields: " + editorFieldByConfigFieldName.keySet());
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    protected @interface ConfigField {
        String value() default "";
    }
}
