package me.evil.opc.api;

import me.evil.opc.OPC;
import org.bukkit.Bukkit;

import java.util.function.Consumer;

public class Resolver {

    private OPC opc;

    public Resolver(OPC opc){
        this.opc = opc;
    }

    public void resolveAsync(
            String username,
            Consumer<Boolean> callback
    ) {

        // Cache first
        Boolean cached = opc.getCache().get(username);
        if (cached != null) {
            callback.accept(cached);
            return;
        }

        Bukkit.getScheduler().runTaskAsynchronously(opc, () -> {
            boolean result = MojangAPI.isValidJavaPlayer(username);
            opc.getCache().put(username, result);
            callback.accept(result);
        });
    }
}