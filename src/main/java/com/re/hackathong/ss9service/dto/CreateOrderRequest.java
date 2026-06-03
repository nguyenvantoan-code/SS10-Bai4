package com.re.hackathong.ss9service.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {

    private Long userId;

    private Double totalAmount;
}