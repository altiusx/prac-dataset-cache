# Project

Scenario: Dataset Cache
Website serves frequently accessed datasets via API.
To reduce database load, you need to implement an LRU (Least Recently Used) cache.
When the cache is full, the least recently accessed dataset gets evicted.

Part 1: Basic LRU Cache
Implement an LRU cache with a fixed capacity. Support get and put operations:
javaLRUCache cache = new LRUCache(3); // capacity 3

cache.put("dataset_1", "Population Data");
cache.put("dataset_2", "GDP Data");
cache.put("dataset_3", "Unemployment Data");

cache.get("dataset_1"); // returns "Population Data" + marks as recently used
cache.put("dataset_4", "CPI Data"); // evicts dataset_2 (least recently used)

cache.get("dataset_2"); // returns null (evicted)
cache.get("dataset_3"); // returns "Unemployment Data"
cache.get("dataset_4"); // returns "CPI Data"

Part 2: Eviction Tracking
Track which datasets have been evicted. Return a list of evicted keys in order of eviction.
javacache.getEvictedKeys(); // → ["dataset_2"]

Part 3: Cache Stats
Return hit rate stats — how many gets were hits vs misses.
javacache.getStats(); // → "Hits: 3, Misses: 1, Hit Rate: 75.00%"

## Run the app

```bash
mvn compile exec:java
```

## Run tests

```bash
mvn test
```

---
