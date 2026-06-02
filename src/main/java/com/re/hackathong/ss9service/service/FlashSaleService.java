package com.re.hackathong.ss9service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    private static final Logger logger =
            LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {

        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {

            // ... logic xử lý mã giảm giá

            logger.info("Áp dụng mã giảm giá thành công cho user: {}", userId);

        } catch (Exception e) {

            logger.error(
                    "Áp dụng mã giảm giá thất bại. User: {}, Code: {}",
                    userId,
                    code,
                    e
            );

        }
    }
}