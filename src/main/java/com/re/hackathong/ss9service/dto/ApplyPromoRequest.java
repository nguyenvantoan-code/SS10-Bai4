package com.re.hackathong.ss9service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplyPromoRequest {

    @NotNull(message = "Order ID không được null")
    private Long orderId;

    @NotBlank(message = "Mã khuyến mãi không được để trống")
    private String promoCode;
}

