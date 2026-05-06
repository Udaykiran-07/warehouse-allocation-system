package com.uday.warehouse.service;

import com.uday.warehouse.entity.Allocation;
import com.uday.warehouse.repository.AllocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AllocationQueryService {

    private final AllocationRepository repo;

    public Page<Allocation> getAll(int page, int size) {
        return repo.findAll(
                PageRequest.of(page, size, Sort.by("allocatedAt").descending())
        );
    }

    public Page<Allocation> byProduct(Long productId, int page, int size) {
        return repo.findByProductId(productId, PageRequest.of(page, size));
    }

    public Page<Allocation> byWarehouse(Long warehouseId, int page, int size) {
        return repo.findByWarehouseId(warehouseId, PageRequest.of(page, size));
    }

    public Page<Allocation> byDate(LocalDateTime start, LocalDateTime end, int page, int size) {
        return repo.findByAllocatedAtBetween(
                start, end, PageRequest.of(page, size)
        );
    }
}