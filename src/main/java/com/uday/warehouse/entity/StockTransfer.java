package com.uday.warehouse.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class StockTransfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sourceWarehouseId;
    private Long targetWarehouseId;
    private Long productId;
    private int quantity;

    private LocalDateTime transferDate;
}