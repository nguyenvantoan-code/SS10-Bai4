package com.re.hackathong.ss9service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO cho các API thành công
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuccessResponse<T> {

    private Integer status;
    private String message;
    private T data;
    private String timestamp;
}

