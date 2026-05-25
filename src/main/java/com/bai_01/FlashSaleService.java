package com.bai_01;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    private static final Logger logger =
            LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {

        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {

            // giả lập logic
            if(code.equals("ERROR")) {
                throw new RuntimeException("Mã giảm giá không hợp lệ");
            }

            logger.info("Áp dụng mã giảm giá thành công!");

        } catch (Exception e) {

            logger.error("Có lỗi khi áp dụng mã giảm giá!", e);

        }
    }
}