package com.lll.travelplanner.service.impl;

import com.lll.travelplanner.dto.LoginPasswordDto;
import com.lll.travelplanner.dto.LoginSmsCodeDto;
import com.lll.travelplanner.dto.RegisterDto;
import com.lll.travelplanner.entity.User;
import com.lll.travelplanner.exception.UserException;
import com.lll.travelplanner.repository.UserRepository;
import com.lll.travelplanner.service.SmsService;
import com.lll.travelplanner.service.UserService;
import com.lll.travelplanner.util.PasswordEncoderUtil;
import com.lll.travelplanner.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoderUtil passwordEncoder;
    @Autowired
    private SmsService smsService;

    // 手机号正则验证
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    @Override
    @Transactional
    public UserVo registerUser(RegisterDto registerDto) {
        // 验证手机号格式
        if (!PHONE_PATTERN.matcher(registerDto.getPhone()).matches()) {
            throw UserException.invalidPhoneFormat(registerDto.getPhone());
        }

        // 验证用户名是否已存在
        if (userRepository.existsByUsername(registerDto.getUserName())) {
            throw UserException.usernameAlreadyExists(registerDto.getUserName());
        }

        // 验证手机号是否已存在
        if (userRepository.existsByPhoneNumber(registerDto.getPhone())) {
            throw UserException.phoneAlreadyRegistered(registerDto.getPhone());
        }

        // 验证密码强度
        if (registerDto.getPassword() == null || registerDto.getPassword().length() < 6) {
            throw UserException.weakPassword();
        }

        // 加密密码并创建用户
        String encodedPassword = passwordEncoder.encode(registerDto.getPassword());
        User user = new User(registerDto.getUserName(), registerDto.getPhone(), encodedPassword);

        User savedUser = userRepository.save(user);
        return convertToVo(savedUser);
    }


    @Override
    @Transactional
    public UserVo loginByPassword(LoginPasswordDto loginPasswordDto) {
        User user = userRepository.findByPhoneNumber(loginPasswordDto.getPhone())
                .orElseThrow(() -> UserException.userNotFound(loginPasswordDto.getPhone()));

        // 验证密码
        if (!passwordEncoder.matches(loginPasswordDto.getPassword(), user.getPassword())) {
            throw UserException.invalidCredentials("密码错误");
        }

        // 更新登录时间
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);
        return convertToVo(user);
    }

    @Override
    @Transactional
    public UserVo loginBySmsCode(LoginSmsCodeDto loginSmsCodeDto) {
        // 验证短信验证码
        if (!smsService.verifySmsCode(loginSmsCodeDto.getPhone(), loginSmsCodeDto.getSmsCode())) {
            throw UserException.invalidSmsCode("验证码错误或已过期");
        }
        User user = userRepository.findByPhoneNumber(loginSmsCodeDto.getPhone())
                .orElseThrow(() -> UserException.userNotFound(loginSmsCodeDto.getPhone()));

        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        return convertToVo(user);
    }

    private UserVo convertToVo(User user) {
        UserVo userVo = new UserVo();
        BeanUtils.copyProperties(user, userVo);
        return userVo;
    }


}