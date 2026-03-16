package com.ogp.datasetcache.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ogp.datasetcache.model.DataPayload;
import com.ogp.datasetcache.model.LRUCache;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CacheService {

    private final LRUCache cache;

    public CacheService(int capacity) {
        this.cache = new LRUCache(capacity);
    }

    public List<DataPayload> processRawData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
            new File("src/main/resources/input.json"),
            new TypeReference<List<DataPayload>>() {}
        );
    }

    public List<String> processOperations(List<DataPayload> operations) {
        List<String> output = new ArrayList<>();
        for (DataPayload payload : operations) {
            if (payload.op.equals("put")) {
                cache.put(payload.key, payload.value);
            } else if (payload.op.equals("get")) {
                output.add(cache.get(payload.key));
            }
        }
        return output;
    }

    // Part 2
    public List<String> getEvictedList() {
        return cache.getEvictedKeys();
    }

    // Part 3
    public Map<String, Double> getStats() {
        Map<String, Double> hitRateMap = new HashMap<>();
        // get the hits and misses from LRUCache
        Double hitRate = calcHitRate(cache.getHits(), cache.getMisses());
        hitRateMap.put("Hits", cache.getHits());
        hitRateMap.put("Misses", cache.getMisses());
        hitRateMap.put("Hit Rate", hitRate);
        return hitRateMap;
    }

    private Double calcHitRate(Double hits, Double misses) {
        // edge case - divide by 0, by right should throw error
        if (hits + misses == 0) return 0.0;
        return ((hits / (hits + misses)) * 100);
    }
}
