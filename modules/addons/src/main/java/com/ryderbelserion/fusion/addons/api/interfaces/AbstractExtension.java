package com.ryderbelserion.fusion.addons.api.interfaces;

import com.ryderbelserion.fusion.addons.api.meta.ExtensionMeta;

public abstract class AbstractExtension extends ExtensionMeta {

    public AbstractExtension() {}

    public void onEnable() {}

    public void onDisable() {}

    public void onReload() {}

    public abstract void setEnabled(final boolean isEnabled);

    public abstract boolean isEnabled();

}