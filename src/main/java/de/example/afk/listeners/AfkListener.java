package de.example.afk.listeners;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AfkListener implements Listener {

    private static final Map<UUID, Long> afkPlayers = Collections.synchronizedMap(new HashMap<>());

    public static boolean isAfk(UUID id) {
        return afkPlayers.containsKey(id);
    }

    public static void setAfk(UUID id, boolean afk) {
        if (afk) afkPlayers.put(id, System.currentTimeMillis());
        else afkPlayers.remove(id);
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        Entity ent = e.getEntity();
        if (ent instanceof Player) {
            Player p = (Player) ent;
            if (isAfk(p.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onDamageByEntity(EntityDamageByEntityEvent e) {
        // Verhindert dass andere Spieler AFK-Spieler angreifen
        if (e.getEntity() instanceof Player) {
            Player victim = (Player) e.getEntity();
            if (isAfk(victim.getUniqueId())) {
                e.setCancelled(true);
            }
        }
        // Verhindert dass AFK-Spieler andere angreifen
        if (e.getDamager() instanceof Player) {
            Player attacker = (Player) e.getDamager();
            if (isAfk(attacker.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onFoodChange(FoodLevelChangeEvent e) {
        // Verhindert Hunger bei AFK-Spielern
        if (e.getEntity() instanceof Player) {
            Player p = (Player) e.getEntity();
            if (isAfk(p.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onTarget(EntityTargetEvent e) {
        if (e.getTarget() instanceof Player) {
            Player p = (Player) e.getTarget();
            if (isAfk(p.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (isAfk(p.getUniqueId())) {
            // Prevent movement by teleporting back to from location
            if (e.getFrom().distanceSquared(e.getTo()) > 0.01) {
                Bukkit.getScheduler().runTaskLater(org.bukkit.plugin.java.JavaPlugin.getPlugin(org.bukkit.plugin.Plugin.class), () -> p.teleport(e.getFrom()), 1L);
            }
        }
    }
}
