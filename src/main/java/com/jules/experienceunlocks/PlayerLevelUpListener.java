package com.jules.experienceunlocks;

import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLevelChangeEvent;

public class PlayerLevelUpListener implements Listener {

    private final ExperienceUnlocks plugin;

    public PlayerLevelUpListener(ExperienceUnlocks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerLevelUp(PlayerLevelChangeEvent event) {
        Player player = event.getPlayer();
        int newLevel = event.getNewLevel();

        if (this.plugin.getConfig() == null) {
            return;
        }

        ConfigurationSection unlocksSection = this.plugin.getConfig().getConfigurationSection("unlocks");
        if (unlocksSection == null) {
            return;
        }

        // Check if the new level matches any of the unlock levels
        for (String baseCommand : unlocksSection.getKeys(false)) {
            if (unlocksSection.getInt(baseCommand) == newLevel) {
                player.sendMessage(ChatColor.GOLD + "Congratulations! You've reached level " + newLevel + " and unlocked the /" + baseCommand + " command!");
            }
        }
    }
}
