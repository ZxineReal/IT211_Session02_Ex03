package com.example.session02_ex03.service;

import com.example.session02_ex03.model.Item;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final Map<Long, Item> itemStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Item createItem(Item item) {
        Long newId = idGenerator.getAndIncrement();
        item.setId(newId);
        itemStore.put(newId, item);
        return item;
    }

    public Item findById(Long id) {
        return itemStore.get(id);
    }

    public Item updateItem(Long id, Item item) {
        if (!itemStore.containsKey(id)) {
            return null;
        }
        item.setId(id);
        itemStore.put(id, item);
        return item;
    }

    public boolean deleteItem(Long id) {
        return itemStore.remove(id) != null;
    }

    public Map<Long, Item> getAllItems() {
        return itemStore;
    }
}