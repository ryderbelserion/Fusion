package com.ryderbelserion.fusion.paper.example.commands.types.subs.items;

import com.ryderbelserion.fusion.paper.builders.items.ItemBuilder;
import com.ryderbelserion.laser.core.api.annotations.Flower;
import com.ryderbelserion.laser.core.api.annotations.other.Permission;
import com.ryderbelserion.laser.core.api.annotations.types.Branch;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemType;

@Branch(value = "item", desc = "The item command for Fusion!")
@Permission(permission = "fusion.item", description = "The item command for Fusion!")
public class ItemCommand {

    @Flower
    public void execute(Player player) {
        final ItemBuilder builder = ItemBuilder.from(ItemType.POTION);

        player.getInventory().addItem(builder.setColor("yellow").asItemStack(player));
    }
}