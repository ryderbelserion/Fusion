package com.ryderbelserion.fusion.paper.loader.exceptions;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class DependencyException extends IllegalStateException {

    public DependencyException(final String message, final Exception exception) {
        super(message, exception);
    }

    public DependencyException(final String message) {
        super(message);
    }
}