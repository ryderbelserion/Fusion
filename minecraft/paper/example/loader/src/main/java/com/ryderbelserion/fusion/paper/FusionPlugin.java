package com.ryderbelserion.fusion.paper;

import com.ryderbelserion.fusion.paper.loader.FusionBootstrap;
import com.ryderbelserion.fusion.paper.loader.objects.reflection.CustomClassLoader;
import org.bukkit.plugin.java.JavaPlugin;

public class FusionPlugin extends JavaPlugin {

    private static final String BOOTSTRAP_CLASS = "com.ryderbelserion.crazycrates.paper.Fusion";
    private static final String JAR_NAME = "fusion-bukkit.jarinjar";

    private final FusionBootstrap bootstrap;

    @SuppressWarnings("resource")
    public FusionPlugin() {
        final CustomClassLoader classLoader = new CustomClassLoader(getClass().getClassLoader(), JAR_NAME);

        this.bootstrap = classLoader.instantiatePlugin(BOOTSTRAP_CLASS, JavaPlugin.class, this);
    }

    @Override
    public void onLoad() {
        this.bootstrap.onLoad();
    }

    @Override
    public void onEnable() {
        this.bootstrap.onEnable();
    }

    @Override
    public void onDisable() {
        this.bootstrap.onDisable();
    }
}