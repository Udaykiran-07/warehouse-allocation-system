package com.uday.warehouse.controller;

import com.uday.warehouse.entity.Allocation;
import com.uday.warehouse.service.AllocationQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/allocations")
@RequiredArgsConstructor
public class AllocationQueryController {

    private final AllocationQueryService service;

    @GetMapping
    public Page<Allocation> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.getAll(page, size);
    }

    @GetMapping("/product/{productId}")
    public Page<Allocation> byProduct(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.byProduct(productId, page, size);
    }

    @GetMapping("/warehouse/{warehouseId}")
    public Page<Allocation> byWarehouse(
            @PathVariable Long warehouseId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.byWarehouse(warehouseId, page, size);
    }

    @GetMapping("/date")
    public Page<Allocation> byDate(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.byDate(start, end, page, size);
    }
}