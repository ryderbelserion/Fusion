package com.ryderbelserion.fusion.paper.builders.items.types.plugins.types.cosmetics;

import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.paper.builders.items.BaseItemBuilder;
import com.ryderbelserion.fusion.paper.builders.items.types.plugins.AbstractCustomItem;
import com.ryderbelserion.fusion.paper.builders.items.types.plugins.types.VanillaItemStack;
import de.skyslycer.hmcwraps.HMCWraps;
import de.skyslycer.hmcwraps.serialization.wrap.PhysicalWrap;
import de.skyslycer.hmcwraps.serialization.wrap.Wrap;
import de.skyslycer.hmcwraps.wrap.WrapsLoader;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;
import java.util.Map;
import java.util.Optional;

public final class HMCCustomItem extends AbstractCustomItem {

    public HMCCustomItem(@NonNull final BaseItemBuilder builder, @NonNull final String item, final boolean isEnabled) {
        super(builder, item, isEnabled);
    }

    private ItemStack itemStack;

    @Override
    public @NonNull Optional<ItemStack> getItemStack() {
        return Optional.ofNullable(this.itemStack);
    }

    @Override
    public @NonNull HMCCustomItem init() {
        final String impl = getImpl();

        if (!this.isEnabled && !this.fusion.isModReady(impl)) {
            new VanillaItemStack(this.builder, this.item).init();

            return this;
        }

        final HMCWraps plugin = (HMCWraps) this.pluginManager.getPlugin(impl);

        if (plugin == null) {
            new VanillaItemStack(this.builder, this.item).init();

            return this;
        }

        final WrapsLoader loader = plugin.getWrapsLoader();

        final Map<String, Wrap> wraps = loader.getWraps();

        if (!wraps.containsKey(this.item)) {
            this.fusion.log(Level.warn, "The id %s does not exist as a %s item! Attempting falling back to vanilla item!", this.item, impl);

            new VanillaItemStack(this.builder, this.item).init();

            return this;
        }

        final Wrap wrap = wraps.get(this.item);

        final PhysicalWrap physical = wrap.getPhysical();

        if (physical == null) {
            this.fusion.log(true, Level.error, "There is no physical wrap associated with %s using %s", this.item, impl);

            return this;
        }

        this.itemStack = physical.toItem(plugin, null);

        return this;
    }

    @Override
    public @NonNull String getImpl() {
        return "HMCWraps";
    }
}