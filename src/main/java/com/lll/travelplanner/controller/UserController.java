package com.lll.travelplanner.controller;

import com.lll.travelplanner.dto.LoginPasswordDto;
import com.lll.travelplanner.dto.LoginSmsCodeDto;
import com.lll.travelplanner.dto.RegisterDto;
import com.lll.travelplanner.service.UserService;
import com.lll.travelplanner.util.MyResponse;
import com.lll.travelplanner.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public String hello(){
        return "hello";
    }

    @PostMapping("/register")
    public MyResponse registerUser(@RequestBody RegisterDto registerDto){
        UserVo user = userService.registerUser(registerDto);
        return MyResponse.success("用户注册成功", user);
    }

    @PostMapping("/login/password")
    public MyResponse loginByPassword(@RequestBody LoginPasswordDto loginPasswordDto){
        UserVo user = userService.loginByPassword(loginPasswordDto);
        return MyResponse.success("登录成功", user);
    }

    @PostMapping("/login/sms-code")
    public MyResponse loginBySmsCode(@RequestBody LoginSmsCodeDto loginSmsCodeDto){
        UserVo user = userService.loginBySmsCode(loginSmsCodeDto);
        return MyResponse.success("登录成功", user);
    }







}
