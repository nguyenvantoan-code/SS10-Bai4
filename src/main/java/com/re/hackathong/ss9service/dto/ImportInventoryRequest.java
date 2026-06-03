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
public class ImportInventoryRequest {

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @NotNull(message = "Số lượng không được null")
    @Min(value = 1, message = "Số lượng phải >= 1")
    private Long quantity;

    @NotNull(message = "Keeper ID không được null")
    private Long keeperId;
}

