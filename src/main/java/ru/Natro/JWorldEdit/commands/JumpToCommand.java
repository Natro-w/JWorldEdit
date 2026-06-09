package ru.Natro.JWorldEdit.commands;

import cn.nukkit.block.Block;
import cn.nukkit.level.Location;
import cn.nukkit.math.Vector3;
import ru.Natro.JWorldEdit.PlayerData;

public class JumpToCommand extends WECommand {

    public JumpToCommand() {
        super("jumpto", "Teleport to the block you are looking at");
    }

    @Override
    public void execute(cn.nukkit.Player player, PlayerData wePlayerData, String[] args) {
        if (!player.isOp() || player.getGamemode() != cn.nukkit.Player.CREATIVE) {
            player.sendMessage("This command is only available for OP players in creative mode");
            return;
        }

        Location loc = player.getLocation();
        Vector3 direction = loc.getDirectionVector();
        Vector3 eyePos = player.getEyePosition();

        double step = 0.5;
        double maxDistance = 300;
        double minDist = 1.5;

        for (double d = minDist; d < maxDistance; d += step) {
            Vector3 check = eyePos.add(direction.getX() * d, direction.getY() * d, direction.getZ() * d);
            Block block = player.getLevel().getBlock((int) Math.floor(check.x), (int) Math.floor(check.y), (int) Math.floor(check.z));

            if (block.getId() != Block.AIR) {
                int topY = player.getLevel().getHighestBlockAt(block.getFloorX(), block.getFloorZ());
                if (topY < block.getFloorY()) {
                    topY = block.getFloorY() + 1;
                }

                Location target = Location.fromObject(
                        new Vector3(block.getFloorX() + 0.5, topY + 1, block.getFloorZ() + 0.5),
                        player.getLevel(), loc.getYaw(), loc.getPitch()
                );
                player.teleport(target, cn.nukkit.event.player.PlayerTeleportEvent.TeleportCause.PLUGIN);
                player.sendMessage("Teleported to " + target.getFloorX() + ", " + target.getFloorY() + ", " + target.getFloorZ());
                return;
            }
        }

        player.sendMessage("No block found within range");
    }
}
