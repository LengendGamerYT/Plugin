package com.jules.experienceunlocks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class CommandPreProcessListener implements Listener {

    private final ExperienceUnlocks plugin;

    public CommandPreProcessListener(ExperienceUnlocks plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCommandPreProcess(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();

        if (player.isOp()) {
            return;
        }

        String commandWithoutSlash = event.getMessage().substring(1);

        ConfigurationSection unlocksSection = plugin.getConfig().getConfigurationSection("unlocks");
        if (unlocksSection == null) {
            return;
        }

        for (String baseCommand : unlocksSection.getKeys(false)) {
            // Check if the typed command starts with the base command, followed by a space or nothing.
            // This prevents 'fly' from matching 'flyspeed'.
            if (commandWithoutSlash.equalsIgnoreCase(baseCommand) || commandWithoutSlash.toLowerCase().startsWith(baseCommand.toLowerCase() + " ")) {

                int requiredLevel = unlocksSection.getInt(baseCommand);

                if (player.getLevel() >= requiredLevel) {
                    // Player has the level. We cancel the original event and run the command from the console
                    // to ensure it executes with proper permissions.
                    event.setCancelled(true);
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "execute as " + player.getUniqueId() + " at @s run " + commandWithoutSlash);
                } else {
                    // Player does not have the required level.
                    event.setCancelled(true);
                    player.sendMessage(ChatColor.RED + "You need to be level " + requiredLevel + " to use the /" + baseCommand + " command.");
                }

                // Command was matched, no need to check further.
                return;
            }
        }
    }
}
