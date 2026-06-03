package com.re.hackathong.ss9service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreateRequest {

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    @NotNull(message = "Số lượng không được null")
    @Min(value = 0, message = "Số lượng phải >= 0")
    private Long quantity;

    @NotBlank(message = "SKU không được để trống")
    private String sku;
}

