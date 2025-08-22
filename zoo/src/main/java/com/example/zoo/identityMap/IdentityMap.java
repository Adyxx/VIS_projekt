package com.example.zoo.identityMap;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import org.hibernate.Hibernate;
@Component
public class IdentityMap<T> {
    private final Map<Long, T> cache = new HashMap<>();

    public T get(Long id) {
        return cache.get(id);
    }



    public void add(Long id, T object) {
        T unproxiedObject = (T) Hibernate.unproxy(object);
        cache.put(id, unproxiedObject);
    }

    public void remove(Long id) {
        cache.remove(id);
    }

    public boolean contains(Long id) {
        return cache.containsKey(id);
    }

    public void clear() {
        cache.clear();
    }
}
