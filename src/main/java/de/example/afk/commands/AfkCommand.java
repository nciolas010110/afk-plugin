package de.example.afk.commands;

import de.example.afk.AfkPlugin;
import de.example.afk.listeners.AfkListener;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class AfkCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can toggle AFK.");
            return true;
        }
        Player p = (Player) sender;
        UUID id = p.getUniqueId();
        if (AfkListener.isAfk(id)) {
            AfkListener.setAfk(id, false);
            p.setInvulnerable(false);
            p.sendMessage(ChatColor.GREEN + "You are no longer AFK.");
            // teleport back to stored location? We keep position
        } else {
            AfkListener.setAfk(id, true);
            p.setInvulnerable(true);
            p.sendMessage(ChatColor.YELLOW + "You are now AFK. You won't take damage and mobs should ignore you.");
        }
        return true;
    }
}
