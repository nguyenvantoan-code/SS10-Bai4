package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.CartRequestDTO;
import com.re.hackathong.ss9service.entity.CartItem;
import com.re.hackathong.ss9service.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addToCart(
            @Valid @RequestBody CartRequestDTO request
    ) {

        log.info(
                "Request POST /api/cart/add userId={}",
                request.getUserId()
        );

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {

        log.info(
                "Request GET /api/cart/{}",
                userId
        );

        return cartService.getCart(userId);
    }
}