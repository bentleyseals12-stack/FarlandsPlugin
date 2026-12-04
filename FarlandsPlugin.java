
package com.example.farlands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class FarlandsPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getLogger().info("--------------------------------");
        getLogger().info("FarlandsPlugin has been enabled!");
        getLogger().info("Farlands system is starting...");
        getLogger().info("--------------------------------");
    }

    @Override
    public void onDisable() {
        getLogger().info("FarlandsPlugin has been disabled.");
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (command.getName().equalsIgnoreCase("farlands")) {

            if (args.length == 1 && args[0].equalsIgnoreCase("info")) {
                sender.sendMessage("§6FarlandsPlugin");
                sender.sendMessage("§aPlugin is running!");
                sender.sendMessage("§eVersion: 1.0.0");
                return true;
            }

            sender.sendMessage("§eFarlands commands:");
            sender.sendMessage("§7/farlands info");
            sender.sendMessage("§7/farlands generate");
            return true;
        }

        return false;
    }
}
