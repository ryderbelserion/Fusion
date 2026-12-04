package com.ryderbelserion.fusion.paper.loader.objects;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class RemoteRelocator {

    public void relocate(final Path input, final Path output, final String pattern, final String relocated) throws IOException {
        final Map<String, String> map = new HashMap<>();

        map.put(pattern, relocated);

        relocate(input, output, map);
    }

    public void relocate(final Path input, final Path output, final Map<String, String> relocations) throws IOException {
        final me.lucko.jarrelocator.JarRelocator relocator = new me.lucko.jarrelocator.JarRelocator(input.toFile(), output.toFile(), relocations);

        relocator.run();
    }
}