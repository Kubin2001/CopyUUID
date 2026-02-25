package org.ptrade.copyUUID;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class CopyUUID extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Copy UUID enabling");
        CopyCommand handler = new CopyCommand();

        getCommand("copyUUID").setExecutor(handler);
        getLogger().info("Copy UUID enabled");

    }

    @Override
    public void onDisable() {
        getLogger().info("Copy UUID disabling");
    }
}
