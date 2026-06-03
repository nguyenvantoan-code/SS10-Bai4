package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.ProductCreateRequest;
import com.re.hackathong.ss9service.entity.Product;
import com.re.hackathong.ss9service.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductRepository productRepository;

    /**
     * Khởi tạo một hàng hóa mới
     *
     * POST /api/products
     * {
     *   "name": "Laptop",
     *   "quantity": 10,
     *   "sku": "SKU001"
     * }
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @Valid @RequestBody ProductCreateRequest request
    ) {
        try {
            Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();

            Product saved = productRepository.save(product);
            log.info("Tạo sản phẩm mới thành công: SKU={}, Name={}", saved.getSku(), saved.getName());

            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            log.error("Lỗi khi tạo sản phẩm", e);
            throw e;
        }
    }
}

