package com.ryderbelserion.fusion.addons.exceptions;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class InvalidExtensionException extends IllegalStateException {

    public InvalidExtensionException(final String message, final Throwable cause) {
        super(message, cause);
    }

    public InvalidExtensionException(final String message) {
        super(message);
    }
}