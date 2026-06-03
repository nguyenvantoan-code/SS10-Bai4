package com.re.hackathong.ss9service.service;

import com.re.hackathong.ss9service.dto.ExportInventoryRequest;
import com.re.hackathong.ss9service.dto.ImportInventoryRequest;
import com.re.hackathong.ss9service.entity.InventoryLog;
import com.re.hackathong.ss9service.entity.Product;
import com.re.hackathong.ss9service.entity.WarehouseKeeper;
import com.re.hackathong.ss9service.repository.InventoryLogRepository;
import com.re.hackathong.ss9service.repository.ProductRepository;
import com.re.hackathong.ss9service.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;
    private final InventoryLogRepository logRepository;

    /**
     * Nhập kho: Tăng số lượng sản phẩm
     */
    @Transactional
    public void importInventory(ImportInventoryRequest request) {
        // Kiểm tra keeper tồn tại
        WarehouseKeeper keeper = keeperRepository.findById(request.getKeeperId())
            .orElseThrow(() -> new IllegalArgumentException(
                "Không tìm thấy nhân viên kho với ID: " + request.getKeeperId()
            ));

        // Kiểm tra sản phẩm tồn tại
        Product product = productRepository.findBySku(request.getSku())
            .orElseThrow(() -> new IllegalArgumentException(
                "Không tìm thấy sản phẩm với SKU: " + request.getSku()
            ));

        // Tăng số lượng
        int result = productRepository.incrementQuantityBySku(
            request.getSku(),
            request.getQuantity()
        );

        if (result == 0) {
            throw new IllegalArgumentException(
                "Cập nhật số lượng sản phẩm thất bại"
            );
        }

        // Ghi log
        logRepository.save(InventoryLog.builder()
            .action("IMPORT")
            .sku(request.getSku())
            .quantityChanged(request.getQuantity())
            .keeperId(request.getKeeperId())
            .build());

        log.info("Nhập kho thành công: SKU={}, Quantity={}, Keeper={}",
            request.getSku(), request.getQuantity(), keeper.getFullName());
    }

    /**
     * Xuất kho: Giảm số lượng sản phẩm
     * Sử dụng @Modifying & @Query để tối ưu (không kéo object lên JVM)
     */
    @Transactional
    public void exportInventory(ExportInventoryRequest request) {
        // Kiểm tra keeper tồn tại
        WarehouseKeeper keeper = keeperRepository.findById(request.getKeeperId())
            .orElseThrow(() -> new IllegalArgumentException(
                "Không tìm thấy nhân viên kho với ID: " + request.getKeeperId()
            ));

        // Kiểm tra sản phẩm tồn tại
        Product product = productRepository.findBySku(request.getSku())
            .orElseThrow(() -> new IllegalArgumentException(
                "Không tìm thấy sản phẩm với SKU: " + request.getSku()
            ));

        // Kiểm tra tồn kho (bẫy dữ liệu - ném exception để test AOP)
        if (product.getQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException(
                "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
            );
        }

        // Giảm số lượng bằng Query trực tiếp (tối ưu - không fetch object)
        int result = productRepository.decrementQuantityBySku(
            request.getSku(),
            request.getQuantity()
        );

        if (result == 0) {
            throw new IllegalArgumentException(
                "Cập nhật số lượng sản phẩm thất bại"
            );
        }

        // Ghi log
        logRepository.save(InventoryLog.builder()
            .action("EXPORT")
            .sku(request.getSku())
            .quantityChanged(request.getQuantity())
            .keeperId(request.getKeeperId())
            .build());

        log.info("Xuất kho thành công: SKU={}, Quantity={}, Keeper={}",
            request.getSku(), request.getQuantity(), keeper.getFullName());
    }

    /**
     * Kiểm kê: Lấy danh sách sản phẩm có tồn kho thấp (quantity < 5)
     */
    @Transactional(readOnly = true)
    public List<Product> getLowStockProducts() {
        List<Product> lowStockProducts = productRepository.findLowStockProducts();

        if (!lowStockProducts.isEmpty()) {
            log.warn("CẢNH BÁO: Có {} sản phẩm tồn kho thấp (< 5)", lowStockProducts.size());
        }

        return lowStockProducts;
    }

    /**
     * Kiểm tra tồn kho có đủ để xuất không
     */
    public boolean checkStock(String sku, Long quantity) {
        Product product = productRepository.findBySku(sku)
            .orElseThrow(() -> new IllegalArgumentException(
                "Không tìm thấy sản phẩm với SKU: " + sku
            ));

        return product.getQuantity() >= quantity;
    }
}

