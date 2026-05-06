package com.uday.warehouse.service;

import com.uday.warehouse.dto.AllocationRequest;
import com.uday.warehouse.entity.Allocation;
import com.uday.warehouse.entity.Warehouse;
import com.uday.warehouse.entity.WarehouseInventory;
import com.uday.warehouse.entity.WarehouseStatus;
import com.uday.warehouse.exception.InsufficientStockException;
import com.uday.warehouse.repository.AllocationRepository;
import com.uday.warehouse.repository.ProductRepository;
import com.uday.warehouse.repository.WarehouseInventoryRepository;
import com.uday.warehouse.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AllocationService {

    private final WarehouseInventoryRepository inventoryRepo;
    private final AllocationRepository allocationRepo;
    private final ProductRepository productRepo;
    private final WarehouseRepository warehouseRepo;

    @Transactional
    public Allocation allocate(AllocationRequest request) {

        // 1. Validate product exists
        productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 2. Get inventories
        List<WarehouseInventory> inventories =
                inventoryRepo.findByProductId(request.getProductId());

        if (inventories.isEmpty()) {
            throw new RuntimeException("No inventory found for product");
        }

        // 3. Select best warehouse (max stock)
        WarehouseInventory selected = inventories.stream()
                .filter(i -> i.getAvailableQuantity() >= request.getQuantity())
                .max(Comparator.comparingInt(WarehouseInventory::getAvailableQuantity))
                .orElseThrow(() -> new InsufficientStockException("Insufficient stock"));

        // 4. Fetch warehouse
        Warehouse warehouse = warehouseRepo.findById(selected.getWarehouseId())
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));

        // 5. Validate warehouse status
        if (warehouse.getStatus() != WarehouseStatus.ACTIVE) {
            throw new RuntimeException("Warehouse is not active");
        }

        // 6. Capacity validation (NEW)
        int currentAllocated = allocationRepo.getTotalAllocated(warehouse.getId());

        if (currentAllocated + request.getQuantity() > warehouse.getCapacity()) {
            throw new IllegalArgumentException("Warehouse capacity exceeded");
        }

        // 7. Reduce stock
        selected.setAvailableQuantity(
                selected.getAvailableQuantity() - request.getQuantity()
        );

        inventoryRepo.save(selected);

        // 8. Save allocation
        Allocation allocation = new Allocation();
        allocation.setProductId(request.getProductId());
        allocation.setWarehouseId(selected.getWarehouseId());
        allocation.setQuantity(request.getQuantity());
        allocation.setAllocatedAt(LocalDateTime.now());
        allocation.setStatus("SUCCESS");

        return allocationRepo.save(allocation);
    }
}