package com.example.bai2.service;

import lombok.extern.slf4j.Slf4j;

@org.springframework.stereotype.Service
@Slf4j
public class Service {
    public void service(String userId, String code) {
        if (code.equals("VIP")) {
            log.info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            log.warn("Mã giảm giá đã hết hạn: {}", code); // Lỗi nghiệp vụ
        } else {
            log.error("Lỗi mất kết nối DB khi check mã: {}", code); // Lỗi hệ thống
        }
    }
}
