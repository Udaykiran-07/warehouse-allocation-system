package com.uday.warehouse.repository;

import com.uday.warehouse.entity.Allocation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

    // Search by product
    Page<Allocation> findByProductId(Long productId, Pageable pageable);

    // Search by warehouse
    Page<Allocation> findByWarehouseId(Long warehouseId, Pageable pageable);

    // Search by date range
    Page<Allocation> findByAllocatedAtBetween(
            LocalDateTime start,
            LocalDateTime end,
            Pageable pageable
    );

    @Query("SELECT COALESCE(SUM(a.quantity), 0) FROM Allocation a WHERE a.warehouseId = :warehouseId")
    int getTotalAllocated(@Param("warehouseId") Long warehouseId);
}