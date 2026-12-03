package com.ryderbelserion.fusion.processor;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ryderbelserion.fusion.annotations.Repository;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import javax.tools.FileObject;
import javax.tools.StandardLocation;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Set;

@SupportedAnnotationTypes({"com.ryderbelserion.fusion.annotations.Repository"})
public class FusionLibraryProcessor extends AbstractProcessor {

    private ProcessingEnvironment environment;
    private Gson gson;

    @Override
    public synchronized void init(final ProcessingEnvironment environment) {
        this.environment = environment;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    @Override
    public boolean process(final Set<? extends TypeElement> annotations, final RoundEnvironment roundEnv) {
        if (roundEnv.processingOver()) {
            return false;
        }

        for (final Element element : roundEnv.getElementsAnnotatedWith(Repository.class)) {
            final Repository repository = element.getAnnotation(Repository.class);

            if (repository == null) {
                continue;
            }

            try {
                final FileObject object = this.environment.getFiler().createResource(StandardLocation.CLASS_OUTPUT, "", repository.cache());

                try (final BufferedWriter writer = new BufferedWriter(object.openWriter())) {
                    this.gson.toJson(repository.name(), writer);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            final String format = repository.format();
            final String cache = repository.cache(); // the cache folder.
            final String name = repository.name();
            final String url = repository.url();

            final Messager messager = this.environment.getMessager();

            messager.printMessage(Diagnostic.Kind.NOTE, "Format: %s, Cache: %s, Name: %s, Url: %s".formatted(format, cache, name, url));
        }

        return false;
    }
}