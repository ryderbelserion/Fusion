package com.ryderbelserion.fusion.paper.loader;

public interface FusionBootstrap {

    void onLoad();

    default void onEnable() {}

    default void onDisable() {}

    Object getLoader();

}