package com.re.hackathong.ss9service.exception;

/**
 * Custom Exception cho các lỗi nghiệp vụ liên quan đến Promotion
 * Được bắt tại Global Exception Handler và trả về HTTP 400
 */
public class PromotionException extends RuntimeException {

    private String errorCode;

    public PromotionException(String message) {
        super(message);
        this.errorCode = "PROMO_ERROR";
    }

    public PromotionException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

