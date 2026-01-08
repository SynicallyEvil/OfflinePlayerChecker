package me.evil.opc;

import me.evil.opc.cache.PlayerCache;
import me.evil.opc.placeholders.OfflineCheckerExpansion;
import org.bukkit.plugin.java.JavaPlugin;

public final class OPC extends JavaPlugin {

    private  OPC instance;
    private PlayerCache cache;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        cache = new PlayerCache();

        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new OfflineCheckerExpansion(this).register();
        }

        getLogger().info("OfflinePlayerChecker enabled");
    }

    public OPC getInstance() {
        return instance;
    }

    public PlayerCache getCache() {
        return cache;
    }
}
