package com.testable.javatesting.utility;

import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Bounded LRU-style cache. Capacity is fixed; entries are evicted instead of growing unbounded.
 */
@Component
public class ReportCache {

    private static final int CAPACITY = 64;
    private final Map<String, Integer> values = new LinkedHashMap<>(CAPACITY, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
            return size() > CAPACITY;
        }
    };

    public synchronized void put(String key, int value) {
        values.put(key, value);
    }

    public synchronized Integer get(String key) {
        return values.get(key);
    }

    public synchronized int size() {
        return values.size();
    }
}
