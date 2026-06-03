package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.ExportInventoryRequest;
import com.re.hackathong.ss9service.dto.ImportInventoryRequest;
import com.re.hackathong.ss9service.entity.Product;
import com.re.hackathong.ss9service.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {

    private final InventoryService inventoryService;

    /**
     * Nhập kho: Tăng số lượng sản phẩm
     *
     * POST /api/inventory/import
     * {
     *   "sku": "SKU001",
     *   "quantity": 50,
     *   "keeperId": 1
     * }
     */
    @PostMapping("/import")
    public ResponseEntity<Map<String, String>> importInventory(
            @Valid @RequestBody ImportInventoryRequest request
    ) {
        try {
            inventoryService.importInventory(request);

            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Nhập kho thành công");

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ - Nhập kho: {}", e.getMessage());

            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Xuất kho: Giảm số lượng sản phẩm
     *
     * POST /api/inventory/export
     * {
     *   "sku": "SKU001",
     *   "quantity": 10,
     *   "keeperId": 1
     * }
     */
    @PostMapping("/export")
    public ResponseEntity<Map<String, String>> exportInventory(
            @Valid @RequestBody ExportInventoryRequest request
    ) {
        try {
            inventoryService.exportInventory(request);

            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Xuất kho thành công");

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ - Xuất kho: {}", e.getMessage());

            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Kiểm kê: Lấy danh sách sản phẩm có tồn kho thấp (quantity < 5)
     *
     * GET /api/inventory/low-stock
     */
    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStockProducts() {
        try {
            List<Product> products = inventoryService.getLowStockProducts();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            log.error("Lỗi khi kiểm kê tồn kho thấp", e);
            throw e;
        }
    }
}

