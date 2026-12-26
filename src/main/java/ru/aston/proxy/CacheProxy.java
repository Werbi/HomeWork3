package ru.aston.proxy;

import java.util.HashMap;
import java.util.Map;

public class CacheProxy implements Database {

    private final Database real = new RealDatabase();
    private final Map<String, String> cache = new HashMap<>();

    @Override
    public String get(String key) {
        if (cache.containsKey(key)) {
            System.out.println("Кэш: отдаю " + key);
        } else {
            cache.put(key, real.get(key));
        }
        return cache.get(key);
    }
}
