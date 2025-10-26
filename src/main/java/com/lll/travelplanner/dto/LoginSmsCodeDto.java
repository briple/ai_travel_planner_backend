package com.lll.travelplanner.dto;

import lombok.Data;

@Data
public class LoginSmsCodeDto {
    private String phone;
    private String smsCode;
}
