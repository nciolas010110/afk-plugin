package de.example.afk;

import org.bukkit.plugin.java.JavaPlugin;

public class AfkPlugin extends JavaPlugin {
    private static AfkPlugin instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        getCommand("afk").setExecutor(new commands.AfkCommand());
        getServer().getPluginManager().registerEvents(new listeners.AfkListener(), this);
        getLogger().info("AfkPlugin enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("AfkPlugin disabled");
    }

    public static AfkPlugin getInstance() {
        return instance;
    }
}
