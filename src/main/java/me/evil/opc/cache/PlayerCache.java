package me.evil.opc.cache;

import me.evil.opc.api.ResolveState;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PlayerCache {

    private final ConcurrentHashMap<String, ResolveState> cache = new ConcurrentHashMap<>();

    public ResolveState get(String name) {
        return cache.get(name.toLowerCase());
    }

    public void put(String name, ResolveState state) {
        cache.put(name.toLowerCase(), state);
    }

    public boolean markPendingIfAbsent(String name) {
        return cache.putIfAbsent(name.toLowerCase(), ResolveState.PENDING) == null;
    }
}
