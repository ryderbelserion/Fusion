package com.ryderbelserion.fusion.velocity.example;

import com.google.inject.Inject;
import com.ryderbelserion.laser.core.objects.keys.LaserKey;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import org.slf4j.Logger;

@Plugin(id = "fusion", description = "The example plugin", authors = "ryderbelserion", version = "1.0.0")
public class Fusion {

    private final Logger logger;

    @Inject
    public Fusion(final Logger logger) {
        this.logger = logger;
    }

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        this.logger.warn("Key: {}", LaserKey.of("test").name());
    }
}