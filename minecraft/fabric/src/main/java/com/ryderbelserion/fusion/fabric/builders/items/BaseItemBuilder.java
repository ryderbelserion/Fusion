package com.ryderbelserion.fusion.fabric.builders.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class BaseItemBuilder<B extends BaseItemBuilder<B>> {

    private final ItemStack itemStack;
    private final Item itemType;

    public BaseItemBuilder(final Item itemType, final int amount) {
        this.itemStack = new ItemStack(this.itemType = itemType, Math.min(amount, 1));
    }

    public @NonNull ItemStack getItemStack() {
        return this.itemStack;
    }

    public @NonNull Item getItemType() {
        return this.itemType;
    }
}