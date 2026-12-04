package com.ryderbelserion.fusion.paper.loader.utils;

import me.lucko.jarrelocator.Relocation;
import org.jspecify.annotations.NonNull;
import java.util.Map;

public class ParseUtils {

    public @NonNull static String replacePlaceholders(@NonNull final String message, @NonNull final Map<String, String> placeholders) {
        if (placeholders.isEmpty()) {
            return message;
        }

        String content = message;

        for (final Map.Entry<String, String> key : placeholders.entrySet()) {
            if (key == null) continue;

            final String placeholder = key.getKey();
            final String value = key.getValue();

            if (placeholder == null && value == null) {
                continue;
            }

            if (placeholder == null) {
                continue;
            }

            if (value == null) {
                continue;
            }

            content = content.replace(placeholder, value).replace(placeholder.toLowerCase(), value);
        }

        return content;
    }

    public static Relocation of(final String id, final String pattern) {
        return new Relocation(pattern, id.replace("{}", "."));
    }
}