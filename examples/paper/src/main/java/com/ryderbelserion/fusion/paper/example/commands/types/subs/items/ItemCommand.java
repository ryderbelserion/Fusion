package com.ryderbelserion.fusion.paper.example.commands.types.subs.items;

import com.ryderbelserion.fusion.paper.builders.items.ItemBuilder;
import com.ryderbelserion.laser.core.api.annotations.Flower;
import com.ryderbelserion.laser.core.api.annotations.other.Permission;
import com.ryderbelserion.laser.core.api.annotations.types.Branch;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemType;

import java.util.List;

@Branch(value = "item", desc = "The item command for Fusion!")
@Permission(permission = "fusion.item", description = "The item command for Fusion!")
public class ItemCommand {

    @Flower
    public void execute(Player player) {
        final ItemBuilder builder = ItemBuilder.from(ItemType.POTION);

        player.sendRichMessage("<red>Is Potion: %s".formatted(builder.isPotion()));

        List.of(
                ItemBuilder.from(ItemType.COPPER_NAUTILUS_ARMOR),
                ItemBuilder.from(ItemType.COPPER_HORSE_ARMOR),
                ItemBuilder.from(ItemType.COPPER_CHESTPLATE),
                ItemBuilder.from(ItemType.LEATHER_BOOTS),
                ItemBuilder.from(ItemType.TURTLE_HELMET)
        ).forEach(type -> player.sendRichMessage("<gold>%s <red>is armor: <gold>%s".formatted(type.asString(), type.isArmor())));

        List.of(
                ItemBuilder.from(ItemType.NETHERITE_PICKAXE),
                ItemBuilder.from(ItemType.NETHERITE_SWORD),
                ItemBuilder.from(ItemType.DIAMOND_PICKAXE),
                ItemBuilder.from(ItemType.COPPER_PICKAXE),
                ItemBuilder.from(ItemType.FISHING_ROD)
        ).forEach(type -> player.sendRichMessage("<gold>%s <red>is tool: <gold>%s".formatted(type.asString(), type.isTool())));

        player.getInventory().addItem(builder.setColor("yellow").asItemStack(player));
    }
}