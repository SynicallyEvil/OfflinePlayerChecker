package me.evil.opc.placeholders;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.evil.opc.OPC;
import me.evil.opc.api.MojangAPI;
import me.evil.opc.api.ResolveState;
import org.bukkit.OfflinePlayer;

public class OfflineCheckerExpansion extends PlaceholderExpansion {

    private final OPC plugin;

    public OfflineCheckerExpansion(OPC plugin) {
        this.plugin = plugin;
    }

    @Override
    public String onRequest(OfflinePlayer player, String params) {
        String username = params;

        if(MojangAPI.isBedrockUsername(username))
            return "false";

        ResolveState state = plugin.getCache().get(username);

        if (state == null) {
            plugin.getResolver().resolveAsync(username);
            return "";
        }

        if (state == ResolveState.PENDING) {
            return "";
        }

        return state == ResolveState.TRUE ? "true" : "false";
    }

    @Override public String getIdentifier() { return "opc"; }
    @Override public String getAuthor() { return "SynicallyEvil"; }
    @Override public String getVersion() { return "1.0.0"; }
}