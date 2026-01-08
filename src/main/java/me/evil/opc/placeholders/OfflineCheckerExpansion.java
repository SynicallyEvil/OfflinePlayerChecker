package me.evil.opc.placeholders;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.evil.opc.OPC;
import me.evil.opc.api.MojangAPI;
import org.bukkit.OfflinePlayer;

public class OfflineCheckerExpansion extends PlaceholderExpansion {

    private final OPC plugin;
    private boolean valid = false;

    public OfflineCheckerExpansion(OPC plugin) {
        this.plugin = plugin;
    }

    @Override
    public String onRequest(OfflinePlayer player, String params) {
        String username = params;

        Boolean cached = plugin.getCache().get(username);
        if (cached != null) return cached.toString();

        if (MojangAPI.isBedrockUsername(username)) return "false";

        plugin.getResolver().resolveAsync(username, result -> {
            this.valid = result;
        });

        plugin.getCache().put(username, valid);

        return String.valueOf(valid);
    }

    @Override public String getIdentifier() { return "opc"; }
    @Override public String getAuthor() { return "SynicallyEvil"; }
    @Override public String getVersion() { return "1.0.0"; }
}