package com.uday.warehouse.service;

import com.uday.warehouse.dto.AllocationRequest;
import com.uday.warehouse.entity.WarehouseInventory;
import com.uday.warehouse.repository.AllocationRepository;
import com.uday.warehouse.repository.ProductRepository;
import com.uday.warehouse.repository.WarehouseInventoryRepository;
import com.uday.warehouse.repository.WarehouseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.mockito.Mockito.*;

class AllocationServiceTest {

    @Mock
    private WarehouseInventoryRepository inventoryRepo;

    @Mock
    private AllocationRepository allocationRepo;

    @Mock
    private ProductRepository productRepo;

    @Mock
    private WarehouseRepository warehouseRepo;

    @InjectMocks
    private AllocationService allocationService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAllocationSuccess() {

        AllocationRequest request = new AllocationRequest();
        request.setProductId(1L);
        request.setQuantity(10);

        WarehouseInventory inventory = new WarehouseInventory();
        inventory.setWarehouseId(1L);
        inventory.setAvailableQuantity(50);

        when(productRepo.findById(1L))
                .thenReturn(java.util.Optional.of(new com.uday.warehouse.entity.Product()));

        when(inventoryRepo.findByProductId(1L))
                .thenReturn(List.of(inventory));

        when(warehouseRepo.findById(1L))
                .thenReturn(java.util.Optional.of(new com.uday.warehouse.entity.Warehouse()));

        allocationService.allocate(request);

        verify(inventoryRepo, atLeastOnce()).save(any());
        verify(allocationRepo, atLeastOnce()).save(any());
    }
}