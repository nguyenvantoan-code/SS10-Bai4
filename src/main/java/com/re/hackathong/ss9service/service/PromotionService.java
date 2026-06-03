package com.re.hackathong.ss9service.service;

import com.re.hackathong.ss9service.dto.ApplyPromoRequest;
import com.re.hackathong.ss9service.dto.PromotionCreateRequest;
import com.re.hackathong.ss9service.entity.Order;
import com.re.hackathong.ss9service.entity.Promotion;
import com.re.hackathong.ss9service.exception.PromotionException;
import com.re.hackathong.ss9service.repository.OrderRepository;
import com.re.hackathong.ss9service.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service xử lý logic khuyến mãi
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    /**
     * Tạo mới một chương trình khuyến mãi
     * Validation: discountPercent phải từ 1 - 100%
     */
    @Transactional
    public Promotion createPromotion(PromotionCreateRequest request) {
        log.debug("Tạo khuyến mãi mới: code={}", request.getCode());

        // Kiểm tra code đã tồn tại chưa
        if (promotionRepository.findByCode(request.getCode()).isPresent()) {
            log.warn("Mã khuyến mãi đã tồn tại: {}", request.getCode());
            throw new PromotionException("PROMO_DUPLICATE",
                "Mã khuyến mãi '" + request.getCode() + "' đã tồn tại");
        }

        // Validation cho discountPercent (1-100) được xử lý bởi @Min @Max
        Promotion promotion = Promotion.builder()
            .code(request.getCode())
            .discountPercent(request.getDiscountPercent())
            .isActive(request.getIsActive())
            .build();

        Promotion saved = promotionRepository.save(promotion);
        log.info("Tạo khuyến mãi thành công: code={}, discountPercent={}%",
            saved.getCode(), saved.getDiscountPercent());

        return saved;
    }

    /**
     * Áp dụng mã giảm giá cho đơn hàng
     *
     * Bẫy dữ liệu:
     * - promoCode = "EXPIRED" → PromotionException (HTTP 400)
     * - promoCode = "CRASH" → NullPointerException (HTTP 500)
     */
    @Transactional
    public Order applyPromotion(ApplyPromoRequest request) {
        log.debug("Áp dụng khuyến mãi: orderId={}, promoCode={}",
            request.getOrderId(), request.getPromoCode());

        // Kiểm tra order tồn tại
        Order order = orderRepository.findById(request.getOrderId())
            .orElseThrow(() -> {
                log.warn("Không tìm thấy đơn hàng: orderId={}", request.getOrderId());
                return new PromotionException("ORDER_NOT_FOUND",
                    "Không tìm thấy đơn hàng với ID: " + request.getOrderId());
            });

        // ========== Bẫy dữ liệu: Test CRASH (NullPointerException -> HTTP 500) ==========
        if ("CRASH".equals(request.getPromoCode())) {
            log.error("Bẫy dữ liệu: Ném NullPointerException để test Global Exception Handler");
            String nullString = null;
            nullString.length();  // Sẽ throw NullPointerException
        }

        // Kiểm tra mã khuyến mãi tồn tại và hoạt động
        Promotion promotion = promotionRepository.findByCode(request.getPromoCode())
            .orElseThrow(() -> {
                log.warn("Mã khuyến mãi không tồn tại: code={}", request.getPromoCode());
                return new PromotionException("PROMO_NOT_FOUND",
                    "Không tìm thấy mã khuyến mãi: " + request.getPromoCode());
            });

        // ========== Bẫy dữ liệu: Test EXPIRED (BusinessException -> HTTP 400) ==========
        if ("EXPIRED".equals(request.getPromoCode())) {
            log.warn("Bẫy dữ liệu: Mã khuyến mãi đã hết hạn");
            throw new PromotionException("PROMO_EXPIRED",
                "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        // Kiểm tra trạng thái hoạt động
        if (!promotion.getIsActive()) {
            log.warn("Mã khuyến mãi không hoạt động: code={}, isActive={}",
                promotion.getCode(), promotion.getIsActive());
            throw new PromotionException("PROMO_INACTIVE",
                "Mã khuyến mãi không hoạt động");
        }

        // Tính toán giảm giá
        Double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;
        Double finalAmount = order.getTotalAmount() - discountAmount;

        // Cập nhật đơn hàng
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        Order updatedOrder = orderRepository.save(order);

        log.info("Áp dụng khuyến mãi thành công: orderId={}, promoCode={}, " +
                "discountAmount={}, finalAmount={}",
            updatedOrder.getId(), promotion.getCode(),
            discountAmount, finalAmount);

        return updatedOrder;
    }
}

