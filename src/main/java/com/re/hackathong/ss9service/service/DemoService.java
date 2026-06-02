if (code.equals("VIP")) {

        // Thành công
        logger.info("Áp dụng thành công cho user: {}", userId);

} else if (code.equals("EXPIRED")) {

        // Lỗi nghiệp vụ
        logger.warn("Mã giảm giá đã hết hạn: {}", code);

} else {

        // Lỗi hệ thống
        logger.error("Lỗi mất kết nối DB khi check mã: {}", code);

}