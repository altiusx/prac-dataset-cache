package com.ogp.datasetcache.service;

import static org.junit.jupiter.api.Assertions.*;

import com.ogp.datasetcache.model.DataPayload;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DatasetCacheServiceTest {

    private CacheService service;

    private List<DataPayload> input;

    // LRU Cache: evicts from cache the item that is the not accessed in awhile
    // input within input.json, add jackson into pom.xml
    // step 1: initialise cache size -> new LRUCache(3) for capacity 3
    // step 2: parse input into List<DataPayload>
    // step 3a: Cache service processes each operation -> LCUCache.put(), get()
    // step 3b: get result from cache, returned as a List<String>

    // within LRUCache, LinkedHashMap<>(initialCapacity, 0.75f, true) to utilise access order -> moves to end of map, so that least recently used is at the front

    @BeforeEach
    void init() {
        // cache will only store 3 items
        service = new CacheService(3);

        // List.of does not allow nulls, use Arrays.asList instead
        input = Arrays.asList(
            new DataPayload("put", "dataset_1", "Population Data"),
            new DataPayload("put", "dataset_2", "GDP Data"),
            new DataPayload("put", "dataset_3", "Unemployment Data"),
            new DataPayload("get", "dataset_1", null), // marks dataset_1 as recently used
            new DataPayload("put", "dataset_4", "CPI Data"), // evicts dataset_2
            new DataPayload("get", "dataset_2", null), // null — evicted
            new DataPayload("get", "dataset_3", null), // "Unemployment Data"
            new DataPayload("get", "dataset_4", null) // "CPI Data"
        );
    }

    // Part 1
    @Test
    void LRUCacheTest() {
        List<String> results = service.processOperations(input);
        assertEquals(
            Arrays.asList("Population Data", null, "Unemployment Data", "CPI Data"),
            results
        );
    }

    // Part 2 - return a list of evicted keys in order of eviction
    @Test
    void getEvictedListTest() {
        service.processOperations(input);
        List<String> evictedList = service.getEvictedList();
        assertEquals(List.of("dataset_2"), evictedList);
    }

    // Part 3 - return hit rate stats (hits, misses, hit rate)
    @Test
    void getStatsTest() {
        service.processOperations(input);
        Map<String, Double> expectedMap = new HashMap<>();
        expectedMap.put("Hits", 3.0);
        expectedMap.put("Misses", 1.0);
        expectedMap.put("Hit Rate", 75.0);
        assertEquals(expectedMap, service.getStats());
    }

    /* --- RED PHASE: define what the code should do, run and watch it fail --- */
    /* --- GREEN PHASE: write bare minimum to pass --- */
    /* --- REFACTOR PHASE: clean up, re-run to confirm still green --- */
}
