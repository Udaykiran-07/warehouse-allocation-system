package com.uday.warehouse.service;

import com.uday.warehouse.dto.StockTransferRequest;
import com.uday.warehouse.entity.StockTransfer;
import com.uday.warehouse.entity.Warehouse;
import com.uday.warehouse.entity.WarehouseInventory;
import com.uday.warehouse.entity.WarehouseStatus;
import com.uday.warehouse.exception.InsufficientStockException;
import com.uday.warehouse.repository.StockTransferRepository;
import com.uday.warehouse.repository.WarehouseInventoryRepository;
import com.uday.warehouse.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class StockTransferService {

    private final WarehouseInventoryRepository inventoryRepo;
    private final StockTransferRepository transferRepo;
    private final WarehouseRepository warehouseRepo;

    @Transactional
    public StockTransfer transfer(StockTransferRequest request) {

        //1. Null validation
        if (request.getSourceWarehouseId() == null ||
                request.getTargetWarehouseId() == null ||
                request.getProductId() == null) {
            throw new RuntimeException("Invalid request: IDs cannot be null");
        }

        //2. Prevent same warehouse transfer
        if (request.getSourceWarehouseId().equals(request.getTargetWarehouseId())) {
            throw new RuntimeException("Source and target warehouse cannot be same");
        }

        //3. Logging (optional but good)
        log.info("Transferring {} units of product {} from {} to {}",
                request.getQuantity(),
                request.getProductId(),
                request.getSourceWarehouseId(),
                request.getTargetWarehouseId());

        // 4. Fetch source inventory
        WarehouseInventory source = inventoryRepo
                .findByWarehouseIdAndProductId(
                        request.getSourceWarehouseId(),
                        request.getProductId()
                )
                .orElseThrow(() -> new RuntimeException("Source warehouse stock not found"));

        // 5. Fetch target inventory
        WarehouseInventory target = inventoryRepo
                .findByWarehouseIdAndProductId(
                        request.getTargetWarehouseId(),
                        request.getProductId()
                )
                .orElseThrow(() -> new RuntimeException("Target warehouse stock not found"));

        // 6. Fetch warehouses
        Warehouse sourceWarehouse = warehouseRepo.findById(request.getSourceWarehouseId())
                .orElseThrow(() -> new RuntimeException("Source warehouse not found"));

        Warehouse targetWarehouse = warehouseRepo.findById(request.getTargetWarehouseId())
                .orElseThrow(() -> new RuntimeException("Target warehouse not found"));

        // 7. Validate warehouse status
        if (sourceWarehouse.getStatus() != WarehouseStatus.ACTIVE) {
            throw new RuntimeException("Source warehouse is not active");
        }

        if (targetWarehouse.getStatus() != WarehouseStatus.ACTIVE) {
            throw new RuntimeException("Target warehouse is not active");
        }

        // 8. Validate stock
        if (source.getAvailableQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock in source warehouse");
        }

        //9. Capacity validation (VERY IMPORTANT)
        int newTargetStock = target.getAvailableQuantity() + request.getQuantity();

        if (newTargetStock > targetWarehouse.getCapacity()) {
            throw new RuntimeException("Target warehouse capacity exceeded");
        }

        // 10. Update stock
        source.setAvailableQuantity(
                source.getAvailableQuantity() - request.getQuantity()
        );

        target.setAvailableQuantity(
                target.getAvailableQuantity() + request.getQuantity()
        );

        inventoryRepo.save(source);
        inventoryRepo.save(target);

        // 11. Save transfer record
        StockTransfer transfer = new StockTransfer();
        transfer.setSourceWarehouseId(request.getSourceWarehouseId());
        transfer.setTargetWarehouseId(request.getTargetWarehouseId());
        transfer.setProductId(request.getProductId());
        transfer.setQuantity(request.getQuantity());
        transfer.setTransferDate(LocalDateTime.now());

        return transferRepo.save(transfer);
    }
}