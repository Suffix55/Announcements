package com.suffix.christmas;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class Announcements extends JavaPlugin
        implements CommandExecutor {

    @Override
    public void onEnable() {
        getCommand("announce").setExecutor(this);
        getLogger().info("Announcements enabled!");
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        if (!sender.isOp()) {
            sender.sendMessage("§cYou don't have permission!");
            return true;
        }

        if (args.length < 1) {
            sender.sendMessage("§cUsage: /announce <message>");
            return true;
        }

        String message = String.join(" ", args);

        String subtitle = ChatColor.translateAlternateColorCodes('&', message);

        for (org.bukkit.entity.Player player : Bukkit.getOnlinePlayers()) {
            player.sendTitle(
                    ChatColor.AQUA + "" + ChatColor.BOLD + "❄ ANNOUNCEMENT ❄",
                    ChatColor.WHITE + "" + ChatColor.BOLD + subtitle,
                    10, 100, 20
            );

            player.playSound(
                    player.getLocation(),
                    Sound.BLOCK_NOTE_BLOCK_CHIME,
                    1.0f,
                    1.0f
            );
        }

        sender.sendMessage("§aannouncement sent!");
        return true;
    }
}