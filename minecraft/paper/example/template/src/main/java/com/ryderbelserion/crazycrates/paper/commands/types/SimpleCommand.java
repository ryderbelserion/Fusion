package com.ryderbelserion.crazycrates.paper.commands.types;

import com.ryderbelserion.crazycrates.paper.Fusion;
import com.ryderbelserion.crazycrates.paper.commands.types.subs.ReloadCommand;
import com.ryderbelserion.crazycrates.paper.commands.types.subs.items.ItemCommand;
import com.ryderbelserion.crazycrates.paper.commands.types.subs.items.SkullCommand;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiBorder;
import com.ryderbelserion.fusion.paper.builders.gui.enums.GuiState;
import com.ryderbelserion.fusion.paper.builders.gui.objects.GuiItem;
import com.ryderbelserion.fusion.paper.builders.gui.types.paginated.PaginatedGui;
import com.ryderbelserion.laser.core.api.AbstractCommand;
import com.ryderbelserion.laser.core.api.annotations.Flower;
import com.ryderbelserion.laser.core.api.annotations.Tree;
import com.ryderbelserion.laser.core.api.annotations.other.Permission;
import com.ryderbelserion.laser.core.enums.PermissionMode;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemType;
import org.bukkit.plugin.java.JavaPlugin;

@Tree(value = "fusion", desc = "The base command for Fusion!")
@Permission(permission = "fusion.use", description = "The base command for Fusion!", mode = PermissionMode.TRUE)
public class SimpleCommand extends AbstractCommand {

    private final JavaPlugin plugin;
    private final Fusion fusion;

    public SimpleCommand(final Fusion fusion) {
        this.fusion = fusion;
        this.plugin = this.fusion.getLoader();

        addBranch(new ReloadCommand(fusion));

        addBranch(new SkullCommand());
        addBranch(new ItemCommand());
    }

    @Flower
    public void execute(Player player) {
        final PaginatedGui gui = PaginatedGui.gui(
                this.plugin,
                player,
                "<red>Example Gui",
                4
        );

        gui.getFiller().fill(GuiBorder.BORDER, ItemType.BLACK_STAINED_GLASS_PANE.createItemStack());

        gui.setDefaultAction(event -> event.setCancelled(true));

        for (int count = 1; count < 31; count++) {
            gui.addPageItem(new GuiItem(ItemType.RED_TERRACOTTA.createItemStack()));
        }

        if (gui.getMaxPages() > 1) {
            gui.addSlotAction(32, ItemType.ARROW.createItemStack(), event -> {
                gui.nextPage();

                final int page = gui.getPageNumber();

                if (page >= gui.getMaxPages()) {
                    gui.updatePageItem(32, ItemType.BLACK_STAINED_GLASS_PANE.createItemStack());
                }
            });
        }

        gui.addState(GuiState.block_all_interactions);

        gui.open(player);

        gui.setTitle(player, "<yellow>New Title");
    }
}