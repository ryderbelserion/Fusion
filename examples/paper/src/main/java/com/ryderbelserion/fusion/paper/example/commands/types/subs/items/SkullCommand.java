package com.ryderbelserion.fusion.paper.example.commands.types.subs.items;

import com.ryderbelserion.fusion.paper.builders.items.ItemBuilder;
import com.ryderbelserion.laser.core.api.annotations.Flower;
import com.ryderbelserion.laser.core.api.annotations.other.Permission;
import com.ryderbelserion.laser.core.api.annotations.types.Branch;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemType;

@Branch(value = "skull", desc = "The skull command for Fusion!")
@Permission(permission = "fusion.skull", description = "The skull command for Fusion!")
public class SkullCommand {

    @Flower
    public void execute(Player player) {
        final ItemBuilder builder = ItemBuilder.from(ItemType.PLAYER_HEAD);

        builder.asSkullBuilder().withName("1ee3126ff2c343da525eef2b93272b9fed36273d0ea08c2616b80009948ad57e").build();

        player.getInventory().addItem(builder.asItemStack(player));
    }
}