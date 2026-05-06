package com.uday.warehouse.controller;

import com.uday.warehouse.entity.Warehouse;
import com.uday.warehouse.entity.WarehouseStatus;
import com.uday.warehouse.exception.ResourceNotFoundException;
import com.uday.warehouse.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseRepository repository;

    // CREATE
    @PostMapping
    public Warehouse create(@RequestBody Warehouse warehouse) {
        return repository.save(warehouse);
    }

    // GET ALL (soft delete handled via @Where OR repository filter)
    @GetMapping
    public List<Warehouse> getAll() {
        return repository.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Warehouse update(@PathVariable Long id, @RequestBody Warehouse updated) {

        Warehouse warehouse = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse with ID " + id + " not found"));

        warehouse.setName(updated.getName());
        warehouse.setLocation(updated.getLocation());
        warehouse.setCapacity(updated.getCapacity());

        return repository.save(warehouse);
    }

    // SOFT DELETE
    @DeleteMapping("/{id}")
    public String softDelete(@PathVariable Long id) {

        Warehouse warehouse = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        warehouse.setDeleted(true);
        warehouse.setStatus(WarehouseStatus.INACTIVE);

        repository.save(warehouse);

        return "Warehouse soft deleted successfully";
    }

    // ACTIVATE / DEACTIVATE
    @PutMapping("/{id}/status")
    public Warehouse updateStatus(
            @PathVariable Long id,
            @RequestParam WarehouseStatus status) {

        Warehouse warehouse = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));

        warehouse.setStatus(status);

        return repository.save(warehouse);
    }
}