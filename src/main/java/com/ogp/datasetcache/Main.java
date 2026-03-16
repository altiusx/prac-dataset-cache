package com.ogp.datasetcache;

import com.ogp.datasetcache.model.DataPayload;
import com.ogp.datasetcache.service.CacheService;
import java.util.List;

public class Main {

    /*
        Assume Cache Capacity 3:

        put dataset_1 → cache: [dataset_1]
        put dataset_2 → cache: [dataset_1, dataset_2]
        put dataset_3 → cache: [dataset_1, dataset_2, dataset_3]  ← full!

        get dataset_1 → returns "Population Data"
                    cache: [dataset_2, dataset_3, dataset_1]  ← dataset_1 moves to back!

        put dataset_4 → cache full! evict from FRONT = dataset_2
                    cache: [dataset_3, dataset_1, dataset_4]

        get dataset_2 → null (evicted!) ❌
        get dataset_3 → "Unemployment Data" ✅
        get dataset_4 → "CPI Data" ✅
    */

    public static void main(String[] args) throws Exception {
        CacheService service = new CacheService(3);

        // Part 1
        List<DataPayload> parsedOps = service.processRawData();
        System.out.println(service.processOperations(parsedOps));

        // Part 2
        System.out.println(service.getEvictedList());

        // Part 3
        System.out.println(service.getStats());
    }
}
