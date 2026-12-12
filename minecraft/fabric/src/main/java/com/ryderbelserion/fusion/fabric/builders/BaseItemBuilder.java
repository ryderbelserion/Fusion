package com.ryderbelserion.fusion.fabric.builders;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class BaseItemBuilder<B extends BaseItemBuilder<B>> {

    private final ItemStack itemStack;
    private final Item itemType;

    public BaseItemBuilder(final Item itemType, final int amount) {
        this.itemStack = new ItemStack(this.itemType = itemType, Math.min(amount, 1));
    }

    public B withDisplayName(final net.kyori.adventure.text.Component component, final DataComponentType type) {
        this.itemStack.set(type, component);

        return (B) this;
    }

    public B withDisplayName(final String displayName, final DataComponentType type) {
        this.itemStack.set(type, displayName);

        return (B) this;
    }

    public B withAmount(final int amount) {
        this.itemStack.setCount(amount);

        return (B) this;
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    public Item getItemType() {
        return this.itemType;
    }
}