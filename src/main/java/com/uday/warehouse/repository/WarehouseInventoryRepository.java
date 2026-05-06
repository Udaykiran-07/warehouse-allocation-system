package com.uday.warehouse.repository;

import com.uday.warehouse.entity.WarehouseInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface WarehouseInventoryRepository extends JpaRepository<WarehouseInventory, Long> {

    List<WarehouseInventory> findByProductId(Long productId);
    Optional<WarehouseInventory> findByWarehouseIdAndProductId(Long warehouseId, Long productId);
}