package com.lll.travelplanner.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SmsService {

    // 模拟存储验证码，实际项目中应该使用 Redis
    private final ConcurrentHashMap<String, String> smsCodeStore = new ConcurrentHashMap<>();
    /**
     * 发送短信验证码（模拟）
     */
    public void sendSmsCode(String phone, String code) {
        smsCodeStore.put(phone, code);
        // 实际项目中这里应该调用短信服务商API
        System.out.println("发送短信验证码到 " + phone + ": " + code);
    }

    /**
     * 验证短信验证码
     */
    public boolean verifySmsCode(String phone, String code) {
        String storedCode = smsCodeStore.get(phone);
        if (storedCode == null) {
            return false;
        }

        boolean isValid = storedCode.equals(code);
        if (isValid) {
            // 验证成功后移除验证码（一次性使用）
            smsCodeStore.remove(phone);
        }
        return isValid;
    }

    /**
     * 生成随机验证码
     */
    public String generateSmsCode() {
        return String.valueOf((int)((Math.random() * 9 + 1) * 100000));
    }
}
