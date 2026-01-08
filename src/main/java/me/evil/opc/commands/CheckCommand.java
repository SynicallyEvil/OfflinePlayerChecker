package me.evil.opc.commands;

import me.evil.opc.OPC;
import me.evil.opc.api.MojangAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class CheckCommand implements CommandExecutor {

    private final OPC plugin;

    public CheckCommand(OPC plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 1) {
            sender.sendMessage("§cUsage: /offlinecheck <username>");
            return true;
        }

        String username = args[0];

        if (MojangAPI.isBedrockUsername(username)) {
            sender.sendMessage("§cBedrock usernames are not supported.");
            return true;
        }

        Boolean cached = plugin.getCache().get(username);
        if (cached != null) {
            sender.sendMessage("§aCached Result: §f" + cached);
            return true;
        }

        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            boolean valid = MojangAPI.isValidJavaPlayer(username);
            plugin.getCache().put(username, valid);

            sender.sendMessage("§aResult for " + username + ": §f" + valid);
        });

        return true;
    }
}
