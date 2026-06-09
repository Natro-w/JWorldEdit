package ru.Natro.JWorldEdit;

import cn.nukkit.plugin.PluginBase;
import java.util.HashMap;
import java.util.Map;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import ru.Natro.JWorldEdit.commands.*;
import ru.Natro.JWorldEdit.commands.geometry.*;
import ru.Natro.JWorldEdit.repository.SchematicRepository;
import ru.Natro.JWorldEdit.repository.impl.SchematicRepositoryImpl;
import ru.Natro.JWorldEdit.service.SchematicService;
import ru.Natro.JWorldEdit.service.impl.SchematicServiceImpl;

@Slf4j
public class JWorldEdit extends PluginBase {

    private final Map<String, PlayerData> players = new HashMap<>();
    private static JWorldEdit instance;
    @Getter private SchematicRepository schematicRepository;
    @Getter private SchematicService schematicService;

    @Override
    public void onEnable() {
        instance = this;

        try {
            this.getServer().getPluginManager().registerEvents(new Listener(), this);

            schematicRepository = new SchematicRepositoryImpl(getDataFolder());
            schematicService = new SchematicServiceImpl(schematicRepository);

            registerCommands();

            this.getLogger().info("JWorldEdit has been enabled successfully");

        } catch (Exception e) {
            this.getLogger().error("Error enabling JWorldEdit: " + e);
        }
    }

    @Override
    public void onDisable() {
        try {
            this.getLogger().info("JWorldEdit has been disabled");
        } catch (Exception e) {
            this.getLogger().error("Error disabling JWorldEdit: " + e);
        }
    }

    private void registerCommands() {
        try {
            this.getServer().getCommandMap().register("worldedit", new HelpCommand());
            this.getServer().getCommandMap().register("worldedit", new PosOneCommand());
            this.getServer().getCommandMap().register("worldedit", new PosTwoCommand());
            this.getServer().getCommandMap().register("worldedit", new WandCommand());
            this.getServer().getCommandMap().register("worldedit", new CopyCommand());
            this.getServer().getCommandMap().register("worldedit", new PasteCommand());
            this.getServer().getCommandMap().register("worldedit", new SetCommand());
            this.getServer().getCommandMap().register("worldedit", new WallsCommand());
            this.getServer().getCommandMap().register("worldedit", new CutCommand());
            this.getServer().getCommandMap().register("worldedit", new UndoCommand());
            this.getServer().getCommandMap().register("worldedit", new DeselCommand());
            this.getServer().getCommandMap().register("worldedit", new ReplaceCommand());
            this.getServer().getCommandMap().register("worldedit", new RotateCommand());
            this.getServer().getCommandMap().register("worldedit", new CylCommand());
            this.getServer().getCommandMap().register("worldedit", new HCylCommand());
            this.getServer().getCommandMap().register("worldedit", new SphereCommand());
            this.getServer().getCommandMap().register("worldedit", new HSphereCommand());
            this.getServer().getCommandMap().register("worldedit", new SchematicCommand(schematicService));
            this.getServer().getCommandMap().register("worldedit", new JumpToCommand());
            this.getServer().getCommandMap().register("worldedit", new ThruCommand());
        } catch (Exception e) {
            this.getLogger().error("Error registering commands: " + e.getMessage());
        }
    }

    public static JWorldEdit get() {
        return instance;
    }

    public PlayerData getWEPlayer(cn.nukkit.Player player) {
        if (player == null) {
            return null;
        }

        String playerName = player.getName().toLowerCase();
        PlayerData data = this.players.get(playerName);

        if (data == null) {
            try {
                data = new PlayerData(player);
                this.players.put(playerName, data);
            } catch (Exception e) {
                this.getLogger().error("Error creating WEPlayer for " + playerName + ": " + e.getMessage());
                return null;
            }
        }

        return data;
    }
}