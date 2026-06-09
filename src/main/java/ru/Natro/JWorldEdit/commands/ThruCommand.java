package ru.Natro.JWorldEdit.commands;

import cn.nukkit.block.Block;
import cn.nukkit.level.Location;
import cn.nukkit.math.Vector3;
import ru.Natro.JWorldEdit.PlayerData;

public class ThruCommand extends WECommand {

    public ThruCommand() {
        super("thru", "Pass through the wall you are looking at");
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

        Block lastSolid = null;
        Vector3 lastSolidPos = null;

        for (double d = minDist; d < maxDistance; d += step) {
            Vector3 check = eyePos.add(direction.getX() * d, direction.getY() * d, direction.getZ() * d);
            int x = (int) Math.floor(check.x);
            int y = (int) Math.floor(check.y);
            int z = (int) Math.floor(check.z);
            Block block = player.getLevel().getBlock(x, y, z);

            if (block.getId() != Block.AIR) {
                if (lastSolid == null) {
                    lastSolid = block;
                    lastSolidPos = new Vector3(x, y, z);
                }
            } else if (lastSolid != null) {
                double midX = lastSolidPos.x + 0.5;
                double midZ = lastSolidPos.z + 0.5;
                Location target = Location.fromObject(
                        new Vector3(midX, y + 1, midZ),
                        player.getLevel(), loc.getYaw(), loc.getPitch()
                );
                player.teleport(target, cn.nukkit.event.player.PlayerTeleportEvent.TeleportCause.PLUGIN);
                player.sendMessage("Passed through to " + target.getFloorX() + ", " + target.getFloorY() + ", " + target.getFloorZ());
                return;
            }
        }

        player.sendMessage("No wall found within range");
    }
}
