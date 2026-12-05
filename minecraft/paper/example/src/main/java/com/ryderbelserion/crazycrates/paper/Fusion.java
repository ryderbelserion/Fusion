package com.ryderbelserion.crazycrates.paper;

import com.ryderbelserion.crazycrates.paper.commands.CommandManager;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.crazycrates.paper.config.ConfigManager;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.core.api.registry.message.adapter.YamlMessageAdapter;
import com.ryderbelserion.fusion.files.enums.FileAction;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.loader.FusionBootstrap;
import com.ryderbelserion.crazycrates.paper.loader.LibraryManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import java.nio.file.Path;
import java.util.List;

public class Fusion implements FusionBootstrap {

    private final JavaPlugin plugin;
    private final Path path;

    private LibraryManager libraryManager;
    private FusionPaper fusion;

    public Fusion(final JavaPlugin plugin) {
        this.plugin = plugin;
        this.path = this.plugin.getDataPath();
    }

    @Override
    public void onLoad() {
        this.libraryManager = new LibraryManager(this.path, this);
        this.libraryManager.init();
    }

    @Override
    public void onEnable() {
        this.fusion = new FusionPaper(this.plugin);
        this.fusion.init();

        final FileManager fileManager = this.fusion.getFileManager();

        new ConfigManager(this.fusion, path).init();

        fileManager.addFolder(this.path.resolve("crates"), FileType.YAML)
                .addFile(this.path.resolve("guis").resolve("test.yml"), FileType.YAML, consumer -> consumer.addAction(FileAction.EXTRACT_FROM_FOLDER))
                .addFolder(this.path.resolve("locale"), "velocity", FileType.YAML)
                .addFolder(this.path.resolve("discord"), FileType.YAML)
                .extractFolder("icons", "velocity", FileType.PNG, path)
                .extractFile("velocity/config.yml", path.resolve("config.yml"))
                .addFile(this.path.resolve("config.yml"), "velocity", FileType.YAML)
                .addFile(this.path.resolve("test.yml"), FileType.YAML);

        fileManager.getYamlFile(this.path.resolve("config.yml")).ifPresent(customFile -> {
            final CommentedConfigurationNode node = customFile.getConfig();

            this.fusion.log(Level.warn, "Node: %s, %s", node.node("test").getBoolean(false), node.node("beans").getBoolean(true));
        });

        fileManager.getFilesByPath(this.path.resolve("crates"), ".yml").forEach(parent -> {
            fileManager.getYamlFile(parent).ifPresent(customFile -> {
                this.fusion.log(Level.warn, "Crate Type: %s", customFile.read("CSGO", "Crate", "CrateType"));
                this.fusion.log(Level.warn, "Custom File: %s", customFile.getPrettyName());
            });
        });

        fileManager.getYamlFile(this.path.resolve("locale").resolve("de-DE.yml")).ifPresent(customFile -> {
            final CommentedConfigurationNode node = customFile.getConfig();

            this.fusion.log(Level.warn, "Node: %s", customFile.read("{prefix}<yellow>Das Plugin wurde neu geladen.", "messages", "reload-plugin"));

            final MessageRegistry registry = this.fusion.getMessageRegistry();

            registry.addKey(FusionKey.key(this.fusion.getNamespace(), "reload_plugin"), new YamlMessageAdapter(node, "{prefix}<yellow>Das Plugin wurde neu geladen. %player_ping%", "messages", "reload-plugin"));
        });

        List.of(
                "test.yml"
        ).forEach(input -> fileManager.extractFile(input, path.resolve("examples").resolve("test.yml")));

        fileManager.getYamlFile(this.path.resolve("test.yml")).ifPresent(customFile -> {
            final CommentedConfigurationNode configuration = customFile.getConfig().node("Locations");

            try {
                configuration.node("1", "World").set(String.class, "world");
                configuration.node("1", "X").set(int.class, 1);
                configuration.node("1", "Y").set(int.class, 2);
                configuration.node("1", "Z").set(int.class, 3);

                customFile.save();
            } catch (SerializationException e) {
                throw new RuntimeException(e);
            }
        });

        fileManager.saveFile(this.path.resolve("test.yml"));

        new CommandManager(this).init();
    }

    @Override
    public void onDisable() {
        this.libraryManager.stop();
    }

    @Override
    public JavaPlugin getLoader() {
        return this.fusion.getPlugin();
    }

    public @NonNull final FusionPaper getFusion() {
        return this.fusion;
    }
}