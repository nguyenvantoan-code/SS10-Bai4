package com.re.hackathong.ss9service.service;

import com.re.hackathong.ss9service.dto.CartRequestDTO;
import com.re.hackathong.ss9service.entity.CartItem;
import com.re.hackathong.ss9service.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartRepository repository;

    private final AtomicLong idGenerator =
            new AtomicLong(1);

    public CartItem addToCart(CartRequestDTO request) {

        log.info(
                "Nhận request thêm sản phẩm. userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        CartItem existingItem =
                repository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                ).orElse(null);

        if (existingItem != null) {

            existingItem.setQuantity(
                    existingItem.getQuantity()
                            + request.getQuantity()
            );

            repository.save(existingItem);

            log.info(
                    "Cộng dồn số lượng thành công. productId={}, quantity={}",
                    existingItem.getProductId(),
                    existingItem.getQuantity()
            );

            return existingItem;
        }

        CartItem newItem = new CartItem(
                idGenerator.getAndIncrement(),
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        repository.save(newItem);

        log.info(
                "Tạo mới CartItem thành công. id={}",
                newItem.getId()
        );

        return newItem;
    }

    public List<CartItem> getCart(String userId) {

        log.info("Lấy giỏ hàng của user={}", userId);

        return repository.findByUserId(userId);
    }
}