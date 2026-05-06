package com.uday.warehouse.controller;

import com.uday.warehouse.dto.AllocationRequest;
import com.uday.warehouse.entity.Allocation;
import com.uday.warehouse.service.AllocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/allocations")
@RequiredArgsConstructor
public class AllocationController {

    private final AllocationService service;

    @PostMapping
    public Allocation allocate(@RequestBody AllocationRequest request) {
        return service.allocate(request);
    }
}