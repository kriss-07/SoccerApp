package com.example.soccerapp.repository;

import com.example.soccerapp.model.SoccerEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Repository<T extends SoccerEntity> {
    protected List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }

    public List<T> getAll() {
        return items;
    }

    public void add(T item) {
        items.add(item);
    }
    
    public void addAll(List<T> itemsToAdd) {
        items.addAll(itemsToAdd);
    }

    public List<T> filter(Predicate<T> predicate) {
        List<T> filteredItems = new ArrayList<>();
        for (T item : this.items) {
            if (predicate.test(item)) {
                filteredItems.add(item);
            }
        }
        return filteredItems;
    }
}
