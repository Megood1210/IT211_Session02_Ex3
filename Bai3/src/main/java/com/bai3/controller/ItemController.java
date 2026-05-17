package com.bai3.controller;


import com.bai3.model.Item;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {
    private final List<Item> items = new ArrayList<>();

    private final AtomicLong nextId = new AtomicLong(1);

    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        item.setId(nextId.getAndIncrement());

        items.add(item);

        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Optional<Item> item = items.stream().filter(i -> i.getId().equals(id)).findFirst();

        return item.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item updatedItem) {
        Optional<Item> existingItem = items.stream().filter(i -> i.getId().equals(id)).findFirst();

        if (existingItem.isPresent()) {
            Item item = existingItem.get();

            item.setName(updatedItem.getName());

            item.setQuantity(updatedItem.getQuantity());

            return ResponseEntity.ok(item);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        Optional<Item> item = items.stream().filter(i -> i.getId().equals(id)).findFirst();

        if (item.isPresent()) {
            items.remove(item.get());

            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}