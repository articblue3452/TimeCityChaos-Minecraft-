package server.timecity;

import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Timecity extends JavaPlugin implements CommandExecutor {

    private static final String TIME_CITY = "TimeCity";
    private boolean pluginEnabled = true;
    private final ThreadLocalRandom rnd = ThreadLocalRandom.current();

    @Override
    public void onEnable() {
        createOrLoadTimeCity();
        if (getCommand("timecity") != null) {
            getCommand("timecity").setExecutor(this);
        } else {
            getLogger().warning("Command 'timecity' not found in plugin.yml!");
        }

        new BukkitRunnable() {
            @Override
            public void run() {
                if (!pluginEnabled) return;
                World tc = Bukkit.getWorld(TIME_CITY);
                if (tc == null) return;
                List<Player> players = tc.getPlayers();
                if (players.isEmpty()) return;

                applyRandomTime(tc);
                applyRandomWeather(tc);
                applyRandomEntityTicks(tc, players);
            }
        }.runTaskTimer(this, 0L, 100L);
        getLogger().info("TimeCityChaos enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("TimeCityChaos disabled.");
    }

    private void createOrLoadTimeCity() {
        if (Bukkit.getWorld(TIME_CITY) != null) return;
        getLogger().info("Creating/Loading world '" + TIME_CITY + "' …");
        WorldCreator wc = new WorldCreator(TIME_CITY)
                .environment(World.Environment.NORMAL)
                .type(WorldType.NORMAL)
                .generateStructures(true);
        wc.createWorld();
    }

    private void applyRandomTime(World world) {
        long[] TIMES = {0L, 6000L, 12000L, 18000L};
        world.setTime(TIMES[rnd.nextInt(TIMES.length)]);
    }

    private void applyRandomWeather(World world) {
        switch (rnd.nextInt(3)) {
            case 0 -> {
                world.setStorm(false);
                world.setThundering(false);
            }
            case 1 -> {
                world.setStorm(true);
                world.setThundering(false);
            }
            case 2 -> {
                world.setStorm(true);
                world.setThundering(true);
            }
        }
    }

    private void applyRandomEntityTicks(World world, List<Player> players) {
        int mode = rnd.nextInt(4);
        float walkSpeed = switch (mode) {
            case 0 -> 0f;
            case 1 -> 0.1f;
            case 2 -> 0.4f;
            default -> 0.2f;
        };

        for (Player p : players) {
            p.setWalkSpeed(walkSpeed);
        }

        boolean aiEnabled = (mode != 0);
        for (LivingEntity e : world.getLivingEntities()) {
            if (!(e instanceof Player)) {
                try {
                    e.setAI(aiEnabled);
                } catch (Exception ignored) {
                }
            }
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Usage: /timecity <on|off>");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "on" -> {
                if (pluginEnabled) {
                    sender.sendMessage(ChatColor.RED + "TimeCityChaos is already ON.");
                } else {
                    pluginEnabled = true;
                    sender.sendMessage(ChatColor.GREEN + "TimeCityChaos is now ON!");
                }
            }
            case "off" -> {
                if (!pluginEnabled) {
                    sender.sendMessage(ChatColor.RED + "TimeCityChaos is already OFF.");
                } else {
                    pluginEnabled = false;
                    sender.sendMessage(ChatColor.RED + "TimeCityChaos is now OFF!");
                }
            }
            default -> sender.sendMessage(ChatColor.RED + "Invalid argument. Usage: /timecity <on|off>");
        }
        return true;
    }
}
