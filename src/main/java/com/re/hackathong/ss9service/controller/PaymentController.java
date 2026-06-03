package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.PaymentRequest;
import com.re.hackathong.ss9service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @RequestBody PaymentRequest request
    ) {

        paymentService.pay(request);

        return "Payment processed";
    }
}