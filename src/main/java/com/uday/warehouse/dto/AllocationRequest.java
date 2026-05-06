package com.uday.warehouse.dto;

import lombok.Data;

@Data
public class AllocationRequest {
    private Long productId;
    private int quantity;
}