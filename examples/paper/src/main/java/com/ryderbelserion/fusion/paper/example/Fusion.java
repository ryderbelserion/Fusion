package com.ryderbelserion.fusion.paper.example;

import com.ryderbelserion.fusion.addons.ExtensionManager;
import com.ryderbelserion.fusion.core.registry.locale.MessageRegistry;
import com.ryderbelserion.fusion.core.registry.locale.adapter.YamlMessageAdapter;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.example.commands.CommandManager;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.paper.example.config.ConfigManager;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.files.enums.FileAction;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.paper.utils.ItemUtils;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import java.nio.file.Path;
import java.util.List;

public class Fusion extends JavaPlugin {
    
    private FusionPaper fusion;

    @Override
    public void onEnable() {
        final Path path = getDataPath();

        this.fusion = new FusionPaper(this);
        this.fusion.init();

        final ExtensionManager extensionManager = new ExtensionManager(path.resolve("extensions"));
        extensionManager.init(this.fusion.getDepth());

        this.fusion.log(true, Level.error, "<gold>Key: %s", ItemUtils.toMojangMapped(Material.ABANDONED_CAMP_MAP.name(), false));

        final FileManager fileManager = this.fusion.getFileRegistry();

        new ConfigManager(this.fusion, path).init();

        fileManager.addFolder(path.resolve("crates"), FileType.YAML)
                .addFile(path.resolve("guis").resolve("test.yml"), FileType.YAML, consumer -> consumer.addAction(FileAction.EXTRACT_FROM_FOLDER))
                .addFolder(path.resolve("locale"), "velocity", FileType.YAML)
                .addFolder(path.resolve("discord"), FileType.YAML)
                .extractFolder("icons", "velocity", FileType.PNG, path)
                .extractFile("velocity/config.yml", path.resolve("config.yml"))
                .addFile(path.resolve("config.yml"), "velocity", FileType.YAML)
                .addFile(path.resolve("test.yml"), FileType.YAML);

        fileManager.getYamlFile(path.resolve("config.yml")).ifPresent(customFile -> {
            final CommentedConfigurationNode node = customFile.getConfig();

            this.fusion.log(Level.warn, "Node: %s, %s", node.node("test").getBoolean(false), node.node("beans").getBoolean(true));
        });

        fileManager.getFilesByPath(path.resolve("crates"), ".yml").forEach(parent -> {
            fileManager.getYamlFile(parent).ifPresent(customFile -> {
                this.fusion.log(Level.warn, "Crate Type: %s", customFile.read("CSGO", "Crate", "CrateType"));
                this.fusion.log(Level.warn, "Custom File: %s", customFile.getPrettyName());
            });
        });

        fileManager.getYamlFile(path.resolve("locale").resolve("de-DE.yml")).ifPresent(customFile -> {
            final CommentedConfigurationNode node = customFile.getConfig();

            this.fusion.log(Level.warn, "Node: %s", customFile.read("{prefix}<yellow>Das Plugin wurde neu geladen.", "messages", "reload-plugin"));

            final MessageRegistry registry = this.fusion.getMessageRegistry();

            registry.addKey(FusionKey.key(this.fusion.getNamespace(), "reload_plugin"), new YamlMessageAdapter(node, "{prefix}<yellow>Das Plugin wurde neu geladen. %player_ping%", "messages", "reload-plugin"));
        });

        List.of(
                "test.yml"
        ).forEach(input -> fileManager.extractFile(input, path.resolve("examples").resolve("test.yml")));

        fileManager.getYamlFile(path.resolve("test.yml")).ifPresent(customFile -> {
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

        fileManager.saveFile(path.resolve("test.yml"));

        new CommandManager(this).init();
    }

    @Override
    public void onDisable() {

    }

    public @NonNull final FusionPaper getFusion() {
        return this.fusion;
    }
}