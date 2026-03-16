package com.ogp.datasetcache.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LRUCache {

    // within LRUCache, LinkedHashMap<>(initialCapacity, 0.75f, true) to utilise access order
    // -> moves to end of map, so that least recently used is at the front
    private Map<String, String> cache;

    private int capacity;

    // part 2
    private List<String> evictedKeys = new ArrayList<>();

    // part 3
    private Double hits = 0.0;

    private Double misses = 0.0;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            // override LinkedHashMap to determine when to evict
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                // part 2 - if eldest is evicted, add the key to track
                if (size() > capacity) {
                    evictedKeys.add(eldest.getKey());
                    return true;
                }
                return false;
            }
        };
    }

    // part 2
    public List<String> getEvictedKeys() {
        return evictedKeys;
    }

    public String get(String key) {
        // part 3 - track hits and misses
        String result = cache.getOrDefault(key, null);
        if (result == null) {
            misses++;
        } else {
            hits++;
        }
        return result;
    }

    public void put(String key, String value) {
        cache.put(key, value);
    }

    // part 3
    public double getHits() {
        return hits;
    }

    public double getMisses() {
        return misses;
    }
}
