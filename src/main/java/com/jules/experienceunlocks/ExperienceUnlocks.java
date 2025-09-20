package com.jules.experienceunlocks;

import org.bukkit.plugin.java.JavaPlugin;

public class ExperienceUnlocks extends JavaPlugin {

    @Override
    public void onEnable() {
        // This saves the default config.yml to the plugin's data folder if one doesn't already exist.
        saveDefaultConfig();

        // Register the event listeners with the server's plugin manager.
        getServer().getPluginManager().registerEvents(new PlayerLevelUpListener(this), this);
        getServer().getPluginManager().registerEvents(new CommandPreProcessListener(this), this);

        // Print a message to the console to confirm the plugin has loaded.
        getLogger().info("ExperienceUnlocks has been enabled successfully!");
    }

    @Override
    public void onDisable() {
        // Print a message to the console when the plugin is shut down.
        getLogger().info("ExperienceUnlocks has been disabled.");
    }
}
