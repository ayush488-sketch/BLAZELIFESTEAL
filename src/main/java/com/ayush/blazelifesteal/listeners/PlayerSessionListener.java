package com.ayush.blazelifesteal.listeners;

import com.ayush.blazelifesteal.BlazeLifeStealPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerSessionListener implements Listener {

    private final BlazeLifeStealPlugin plugin;

    public PlayerSessionListener(BlazeLifeStealPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        if (plugin != null) {
            plugin.saveAllData();
        }
    }
}
