package com.ryderbelserion.crazycrates.paper.commands;

import com.ryderbelserion.crazycrates.paper.Fusion;
import com.ryderbelserion.crazycrates.paper.commands.types.SimpleCommand;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.ryderbelserion.laser.paper.PaperCommandRegistry;
import org.jspecify.annotations.NullMarked;
import java.util.List;

@NullMarked
public class CommandManager {

    private final PaperCommandRegistry registry;
    private final Fusion fusion;

    public CommandManager(final Fusion fusion) {
        this.registry = new PaperCommandRegistry(fusion.getLoader());
        this.fusion = fusion;
    }

    public void init() {
        this.registry.registerSuggestion(LaserKey.of("amount"), _ -> List.of(1, 2, 3, 4, 5));

        List.of(
                new SimpleCommand(this.fusion)
        ).forEach(registry::registerTree);
    }
}