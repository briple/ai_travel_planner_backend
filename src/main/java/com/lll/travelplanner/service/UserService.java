package com.lll.travelplanner.service;

import com.lll.travelplanner.dto.LoginPasswordDto;
import com.lll.travelplanner.dto.LoginSmsCodeDto;
import com.lll.travelplanner.dto.RegisterDto;
import com.lll.travelplanner.vo.UserVo;

public interface UserService {
    UserVo registerUser(RegisterDto registerDto);

    UserVo loginByPassword(LoginPasswordDto loginPasswordDto);

    UserVo loginBySmsCode(LoginSmsCodeDto loginSmsCodeDto);

    void sendSmsCode(String phone);
}
