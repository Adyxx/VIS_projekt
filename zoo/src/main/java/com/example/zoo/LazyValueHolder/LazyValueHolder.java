package com.example.zoo.LazyValueHolder;

import java.util.function.Supplier;

public class LazyValueHolder<T> {
    private T value;
    private Supplier<T> loader;

    public LazyValueHolder(Supplier<T> loader) {
        this.loader = loader;
    }

    public T getValue() {
        if (value == null) {
            value = loader.get();
        }
        return value;
    }
}
