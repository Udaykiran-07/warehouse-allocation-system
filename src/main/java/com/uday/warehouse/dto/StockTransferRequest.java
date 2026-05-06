package com.uday.warehouse.dto;

import lombok.Data;

@Data
public class StockTransferRequest {

    private Long sourceWarehouseId;
    private Long targetWarehouseId;
    private Long productId;
    private int quantity;
}