package me.evil.opc;

import me.evil.opc.api.Resolver;
import me.evil.opc.cache.PlayerCache;
import me.evil.opc.placeholders.OfflineCheckerExpansion;
import org.bukkit.plugin.java.JavaPlugin;

public final class OPC extends JavaPlugin {

    private OPC instance;
    private PlayerCache cache;
    private Resolver res;

    @Override
    public void onEnable() {
        instance = this;

        cache = new PlayerCache();
        res = new Resolver(this);

        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new OfflineCheckerExpansion(this).register();
        }

        getLogger().info("OfflinePlayerChecker enabled");
    }

    public OPC getInstance() {
        return instance;
    }

    public Resolver getResolver() {
        return res;
    }

    public PlayerCache getCache() {
        return cache;
    }
}
