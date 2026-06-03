package com.re.hackathong.ss9service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreateRequest {

    @NotNull(message = "Tổng tiền không được null")
    @Positive(message = "Tổng tiền phải > 0")
    private Double totalAmount;
}

