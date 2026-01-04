package com.oauth.authbackend.utility;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class LocalCache {
    private final Map<String, Object> cache;

    public LocalCache() {
        this.cache = new HashMap<>();
    }

    public void put(String key, Object value) {
        cache.put(key, value);
    }

    public Object get(String key) {
        return cache.get(key);
    }

    public boolean containsKey(String key) {
        return cache.containsKey(key);
    }

    public void delete(String key) {
        cache.remove(key);
    }
}
