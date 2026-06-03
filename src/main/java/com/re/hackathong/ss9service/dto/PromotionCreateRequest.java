package com.re.hackathong.ss9service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromotionCreateRequest {

    @NotBlank(message = "Mã khuyến mãi không được để trống")
    private String code;

    @NotNull(message = "Phần trăm giảm giá không được null")
    @Min(value = 1, message = "Phần trăm giảm giá phải >= 1")
    @Max(value = 100, message = "Phần trăm giảm giá phải <= 100")
    private Integer discountPercent;

    @NotNull(message = "Trạng thái kích hoạt không được null")
    private Boolean isActive;
}

