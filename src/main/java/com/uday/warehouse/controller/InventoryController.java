package com.uday.warehouse.controller;

import com.uday.warehouse.entity.WarehouseInventory;
import com.uday.warehouse.repository.WarehouseInventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final WarehouseInventoryRepository repository;

    @PostMapping
    public WarehouseInventory create(@RequestBody WarehouseInventory inventory) {
        return repository.save(inventory);
    }

    @GetMapping
    public List<WarehouseInventory> getAll() {
        return repository.findAll();
    }
}