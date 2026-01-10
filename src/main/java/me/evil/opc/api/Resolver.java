package me.evil.opc.api;

import me.evil.opc.OPC;
import org.bukkit.Bukkit;

public class Resolver {

    private OPC opc;

    public Resolver(OPC opc){
        this.opc = opc;
    }

    public void resolveAsync(String username) {
        if (!opc.getCache().markPendingIfAbsent(username)) {
            return;
        }

        Bukkit.getScheduler().runTaskAsynchronously(opc, () -> {
            boolean valid = MojangAPI.isValidJavaPlayer(username);

            opc.getCache().put(
                    username,
                    valid ? ResolveState.TRUE : ResolveState.FALSE
            );
        });
    }
}