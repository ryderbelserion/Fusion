package com.ryderbelserion.fusion.paper;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.FusionCore;
import com.ryderbelserion.fusion.core.permissions.PermissionContext;
import com.ryderbelserion.fusion.core.utils.StringUtils;
import com.ryderbelserion.fusion.impl.keys.RootKeys;
import com.ryderbelserion.fusion.paper.builders.gui.GuiManager;
import com.ryderbelserion.fusion.paper.builders.gui.types.GuiListener;
import com.ryderbelserion.fusion.paper.utils.ColorUtils;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import me.arcaniax.hdb.api.HeadDatabaseAPI;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class FusionPaper extends FusionCore<Audience> {

    private PluginManager pluginManager;
    private ComponentLogger logger;
    private GuiManager guiManager;
    private JavaPlugin plugin;
    private Server server;

    public FusionPaper(@NonNull final JavaPlugin plugin) {
        super(plugin.getDataPath(), plugin.getName(), RootKeys.class);

        this.logger = plugin.getComponentLogger();
        this.server = plugin.getServer();
        this.plugin = plugin;

        this.pluginManager = this.server.getPluginManager();
    }

    public FusionPaper(@NonNull final BootstrapContext context) {
        super(context.getDataDirectory(), context.getConfiguration().getName(), RootKeys.class);
    }

    private HeadDatabaseAPI api;

    @Override
    public @NonNull FusionPaper post() {
        this.guiManager = new GuiManager();

        if (isModReady("HeadDatabase") && this.api == null) {
            this.api = new  HeadDatabaseAPI();
        }

        this.pluginManager.registerEvents(new GuiListener(), this.plugin);

        return this;
    }

    @Override
    public @NonNull FusionPaper reload() {
        super.reload();

        return this;
    }

    @Override
    public void log(final boolean isVerbose, @NonNull final Level level, @NonNull final String message, @NonNull final Exception exception, final Object @NonNull... args) {
        if (!isVerbose) return;

        final Component component = asComponent(message.formatted(args));

        switch (level) {
            case warn -> this.logger.warn(component, exception);
            case error -> this.logger.error(component, exception);
            case info -> this.logger.info(component, exception);
        }
    }

    @Override
    public void log(final boolean isVerbose, @NonNull final Level level, @NonNull final String message, final Object @NonNull... args) {
        if (!isVerbose) return;

        final Component component = asComponent(message.formatted(args));

        switch (level) {
            case warn -> this.logger.warn(component);
            case error -> this.logger.error(component);
            case info -> this.logger.info(component);
        }
    }

    @Override
    public @NonNull String papi(@Nullable final Audience sender, @NonNull final String message) {
        return isModReady("PlaceholderAPI") && sender instanceof Player player ? PlaceholderAPI.setPlaceholders(player, message) : message;
    }

    @Override
    public void registerPermission(@NonNull final PermissionContext context) {
        final String node = context.getPermission();

        if (this.pluginManager.getPermission(node) != null) {
            return;
        }

        final Permission permission = new Permission(node, context.getDescription(), switch (context.getType()) {
            case TRUE -> PermissionDefault.TRUE;
            case FALSE -> PermissionDefault.FALSE;
            case OP -> PermissionDefault.OP;
            case NOT_OP -> PermissionDefault.NOT_OP;
        }, context.getChildren());

        this.pluginManager.addPermission(permission);
    }

    @Override
    public @NonNull List<String> convertList(@NonNull final List<String> messages, final boolean isMessage) {
        final List<String> lines = new ArrayList<>();

        for (final String message : messages) {
            if (message.isBlank()) {
                lines.add(message);

                continue;
            }

            lines.add(ColorUtils.convert(message, isMessage));
        }

        return lines;
    }

    @Override
    public @NonNull String convert(@NonNull final String message, final boolean isMessage) {
        return ColorUtils.convert(message, isMessage);
    }

    @Override
    public @NonNull String convert(@NonNull final List<String> messages, final boolean isMessage) {
        return StringUtils.toString(ColorUtils.convert(messages, isMessage));
    }

    @Override
    public boolean isModReady(@NonNull final FusionKey key) {
        return isModReady(key.getValue());
    }

    @Override
    public boolean isModReady(@NonNull final String key) {
        return this.pluginManager.isPluginEnabled(key);
    }

    @Override
    public @NonNull String getNamespace() {
        return this.plugin.namespace();
    }

    public @NonNull PlayerProfile createProfile(@NonNull final UUID uuid, @Nullable final String name) {
        return this.server.createProfile(uuid, name);
    }

    public @NonNull FusionPaper setPlugin(@NonNull final JavaPlugin plugin) {
        this.plugin = plugin;

        this.server = this.plugin.getServer();
        this.pluginManager = this.server.getPluginManager();

        return this;
    }

    public @NonNull Optional<HeadDatabaseAPI> getHeadApi() {
        return Optional.ofNullable(this.api);
    }

    public @NonNull GuiManager getGuiManager() {
        return this.guiManager;
    }

    public @NonNull JavaPlugin getPlugin() {
        return this.plugin;
    }

    public @NonNull Server getServer() {
        return this.server;
    }
}