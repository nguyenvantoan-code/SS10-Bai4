package com.re.hackathong.ss9service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseKeeperCreateRequest {

    @NotBlank(message = "Tên nhân viên không được để trống")
    private String fullName;

    @NotBlank(message = "Staff code không được để trống")
    private String staffCode;
}

