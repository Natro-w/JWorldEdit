package ru.Natro.JWorldEdit;

import cn.nukkit.block.Block;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.block.BlockBreakEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.item.Item;
import lombok.extern.slf4j.Slf4j;
import ru.Natro.JWorldEdit.commands.JumpToCommand;
import ru.Natro.JWorldEdit.commands.ThruCommand;

@SuppressWarnings("unused")
@Slf4j
public class Listener implements cn.nukkit.event.Listener {
    private static final String WAND_NAME = "WorldEdit Wand Axe";

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        try {
            cn.nukkit.Player player = event.getPlayer();
            Block block = event.getBlock();
            Item item = player.getInventory().getItemInHand();

            if (!player.hasPermission("we.command")) {
                return;
            }

            if (item.getId() == 271 && isWandItem(item)) { // Wooden axe
                PlayerData data = JWorldEdit.get().getWEPlayer(player);
                if (data != null && data.getSelection() != null) {
                    data.getSelection().setPosTwo(block.getLocation().clone());
                    player.sendMessage("Selected second position at " +
                            block.getFloorX() + ", " + block.getFloorY() + ", " + block.getFloorZ());
                }
                event.setCancelled(true);
            } else if (item.getId() == COMPASS_ID && player.isOp() && player.isCreative()) {
                event.setCancelled(true);
            }
        } catch (Exception e) {
            log.error("Error: ", e);
        }
    }

    private static final int COMPASS_ID = 345;

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        try {
            cn.nukkit.Player player = event.getPlayer();
            Block block = event.getBlock();
            Item item = player.getInventory().getItemInHand();

            if (!player.hasPermission("we.command")) {
                return;
            }

            if (item.getId() == 271 && isWandItem(item)) {
                PlayerData data = JWorldEdit.get().getWEPlayer(player);
                if (data == null || data.getSelection() == null) {
                    return;
                }

                switch (event.getAction()) {
                    case LEFT_CLICK_BLOCK:
                        data.getSelection().setPosTwo(block.getLocation().clone());
                        player.sendMessage("Selected second position at " +
                                block.getFloorX() + ", " + block.getFloorY() + ", " + block.getFloorZ());
                        break;
                    case RIGHT_CLICK_BLOCK:
                        data.getSelection().setPosOne(block.getLocation().clone());
                        player.sendMessage("Selected first position at " +
                                block.getFloorX() + ", " + block.getFloorY() + ", " + block.getFloorZ());
                        break;
                }

                event.setCancelled(true);
            } else if (item.getId() == COMPASS_ID && player.isOp() && player.isCreative()) {
                event.setCancelled(true);

                switch (event.getAction()) {
                    case LEFT_CLICK_BLOCK:
                    case LEFT_CLICK_AIR:
                        new JumpToCommand().execute(player, (PlayerData) null, new String[0]);
                        break;
                    case RIGHT_CLICK_BLOCK:
                    case RIGHT_CLICK_AIR:
                        new ThruCommand().execute(player, (PlayerData) null, new String[0]);
                        break;
                }
            }
        } catch (Exception e) {
            log.error("Error: ", e);
        }
    }

    private boolean isWandItem(Item item) {
        if (item == null) return false;
        String customName = item.getCustomName();
        return customName != null && customName.equals(WAND_NAME);
    }
}