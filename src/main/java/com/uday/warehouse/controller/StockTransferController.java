package com.uday.warehouse.controller;

import com.uday.warehouse.dto.StockTransferRequest;
import com.uday.warehouse.entity.StockTransfer;
import com.uday.warehouse.service.StockTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfer")
@RequiredArgsConstructor
public class StockTransferController {

    private final StockTransferService service;

    @PostMapping
    public StockTransfer transfer(@RequestBody StockTransferRequest request) {
        return service.transfer(request);
    }
}