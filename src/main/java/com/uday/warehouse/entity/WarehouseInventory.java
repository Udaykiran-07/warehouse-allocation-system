package com.uday.warehouse.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class WarehouseInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long warehouseId;
    private Long productId;

    private int availableQuantity;

    @Version
    private Integer version; // important for concurrency
}