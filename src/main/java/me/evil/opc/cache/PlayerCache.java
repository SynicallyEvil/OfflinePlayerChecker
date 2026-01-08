package me.evil.opc.cache;

import java.util.HashMap;
import java.util.Map;

public class PlayerCache {

    private final Map<String, CacheEntry> cache = new HashMap<>();

    public Boolean get(String username) {
        CacheEntry entry = cache.get(username.toLowerCase());
        if (entry == null) return null;
        return entry.valid;
    }

    public void put(String username, boolean valid) {
        cache.put(username.toLowerCase(), new CacheEntry(valid));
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
