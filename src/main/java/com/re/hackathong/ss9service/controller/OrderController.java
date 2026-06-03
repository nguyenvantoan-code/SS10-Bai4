package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.OrderCreateRequest;
import com.re.hackathong.ss9service.entity.Order;
import com.re.hackathong.ss9service.repository.OrderRepository;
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
 * Controller xử lý các API liên quan đến Order
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderRepository orderRepository;

    /**
     * POST /api/orders
     * Tạo mới một đơn hàng
     *
     * Request:
     * {
     *   "totalAmount": 1000000
     * }
     */
    @PostMapping
    public ResponseEntity<Order> createOrder(
            @Valid @RequestBody OrderCreateRequest request
    ) {
        log.debug("API: Tạo đơn hàng - totalAmount: {}", request.getTotalAmount());

        Order order = Order.builder()
            .totalAmount(request.getTotalAmount())
            .discountAmount(0.0)
            .finalAmount(request.getTotalAmount())
            .build();

        Order saved = orderRepository.save(order);
        log.info("Tạo đơn hàng thành công: orderId={}, totalAmount={}",
            saved.getId(), saved.getTotalAmount());

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}

