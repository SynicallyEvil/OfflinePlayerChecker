package me.evil.opc.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PlayerCache {

    private final Map<String, CacheEntry> cache = new ConcurrentHashMap<>();


    public Boolean get(String name) {
        CacheEntry entry = cache.get(name.toLowerCase());
        if (entry == null) return null;

        return entry.valid;
    }

    public void put(String name, boolean valid) {
        cache.put(name.toLowerCase(), new CacheEntry(valid));
    }

    private static class CacheEntry {
        boolean valid;
        long timestamp;

        CacheEntry(boolean valid) {
            this.valid = valid;
            this.timestamp = System.currentTimeMillis();
        }
    }
}
