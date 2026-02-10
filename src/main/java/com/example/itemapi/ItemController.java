package com.example.itemapi;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final List<Item> items = new ArrayList<>();
    private int currentId = 1;

    // Add a new item
    @PostMapping
    public Item createItem(@Valid @RequestBody Item item) {
        item.setId(currentId++);
        items.add(item);
        return item;
    }

    // Get item by ID
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable int id) {
        return items.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
