package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.ApplyPromoRequest;
import com.re.hackathong.ss9service.dto.PromotionCreateRequest;
import com.re.hackathong.ss9service.entity.Order;
import com.re.hackathong.ss9service.entity.Promotion;
import com.re.hackathong.ss9service.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller xử lý các API liên quan đến khuyến mãi
 */
@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
@Slf4j
public class PromotionController {

    private final PromotionService promotionService;

    /**
     * POST /api/promo
     * Tạo mới một chương trình khuyến mãi
     *
     * Request:
     * {
     *   "code": "SUMMER2024",
     *   "discountPercent": 20,
     *   "isActive": true
     * }
     */
    @PostMapping
    public ResponseEntity<Promotion> createPromotion(
            @Valid @RequestBody PromotionCreateRequest request
    ) {
        log.debug("API: Tạo khuyến mãi - code: {}", request.getCode());

        Promotion promotion = promotionService.createPromotion(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(promotion);
    }

    /**
     * POST /api/promo/apply
     * Áp dụng mã giảm giá cho đơn hàng
     *
     * Request:
     * {
     *   "orderId": 1,
     *   "promoCode": "SUMMER2024"
     * }
     */
    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromotion(
            @Valid @RequestBody ApplyPromoRequest request
    ) {
        log.debug("API: Áp dụng khuyến mãi - orderId: {}, promoCode: {}",
            request.getOrderId(), request.getPromoCode());

        Order order = promotionService.applyPromotion(request);

        return ResponseEntity.ok(order);
    }
}

