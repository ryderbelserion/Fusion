package com.ryderbelserion.crazycrates.paper.commands.types.subs;

import com.ryderbelserion.crazycrates.paper.Fusion;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.core.api.registry.message.adapter.interfaces.AbstractMessageAdapter;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.laser.core.api.annotations.ArgName;
import com.ryderbelserion.laser.core.api.annotations.other.Permission;
import com.ryderbelserion.laser.core.api.annotations.other.Suggestion;
import com.ryderbelserion.laser.core.api.annotations.types.Leaf;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;
import java.util.Map;
import java.util.Optional;

public class ReloadCommand {

    private final FusionPaper paper;
    private final Fusion fusion;
    private final JavaPlugin plugin;

    public ReloadCommand(@NonNull final Fusion fusion) {
        this.fusion = fusion;
        this.paper = this.fusion.getFusion();
        this.plugin = this.fusion.getLoader();
    }

    @Leaf(value = "reload", desc = "Reloads the plugin!")
    @Permission(permission = "fusion.reload", description = "Reloads the plugin!")
    public void execute(CommandSender sender, @Suggestion(type = int.class, name = "amount") @ArgName("amount") int amount) {
        sender.sendRichMessage("<yellow>%s Amount</yellow>".formatted(amount));

        this.paper.reload();

        final MessageRegistry registry = this.paper.getMessageRegistry();

        final Map<FusionKey, AbstractMessageAdapter> messages = registry.getMessages().get(registry.getDefaultKey());

        final FusionKey key = FusionKey.key(this.paper.getNamespace(), "reload_plugin");

        this.paper.log(Level.warn, "Contains: %s", messages.containsKey(key));

        messages.forEach(((fusionKey, adapter) -> {
            this.paper.log(Level.warn, "Adapter: %s", fusionKey.asString());
            this.paper.log(Level.warn, "Message: %s", adapter.getValue());
        }));

        final Optional<AbstractMessageAdapter> msg = registry.getMessage(key);

        if (msg.isEmpty()) {
            this.paper.log(Level.warn, "Message is empty!");

            return;
        }

        sender.sendRichMessage(msg.get().getValue(sender));

        final FileManager fileManager = this.paper.getFileManager();

        fileManager.refresh(false).addFile(this.plugin.getDataPath().resolve("guis").resolve("test.yml"), FileType.YAML);
    }
}