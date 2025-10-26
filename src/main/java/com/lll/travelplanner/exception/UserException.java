package com.lll.travelplanner.exception;

import lombok.Getter;

@Getter
public class UserException extends RuntimeException {
    private final String code;
    private final String message;
    private final Object data;

    // 异常类型枚举
    public enum ErrorType {
        USER_ALREADY_EXISTS("USER_ALREADY_EXISTS", "用户已存在"),
        USER_NOT_FOUND("USER_NOT_FOUND", "用户不存在或已被禁用"),
        INVALID_CREDENTIALS("INVALID_CREDENTIALS", "用户名或密码错误"),
        INVALID_SMS_CODE("INVALID_SMS_CODE", "短信验证码错误或已过期"),
        WEAK_PASSWORD("WEAK_PASSWORD", "密码强度不足"),
        USER_DISABLED("USER_DISABLED", "用户已被禁用"),
        PHONE_ALREADY_REGISTERED("PHONE_ALREADY_REGISTERED", "手机号已注册"),
        USERNAME_ALREADY_EXISTS("USERNAME_ALREADY_EXISTS", "用户名已存在"),
        PHONE_NOT_REGISTERED("PHONE_NOT_REGISTERED", "手机号未注册"),
        INVALID_PHONE_FORMAT("INVALID_PHONE_FORMAT", "手机号格式不正确");

        private final String code;
        private final String defaultMessage;

        ErrorType(String code, String defaultMessage) {
            this.code = code;
            this.defaultMessage = defaultMessage;
        }

        public String getCode() {
            return code;
        }

        public String getDefaultMessage() {
            return defaultMessage;
        }
    }

    // 异常信息配置表
    private static final java.util.Map<ErrorType, String> ERROR_MESSAGES = java.util.Map.of(
            ErrorType.USER_ALREADY_EXISTS, "用户已存在: %s",
            ErrorType.USER_NOT_FOUND, "用户不存在: %s",
            ErrorType.INVALID_CREDENTIALS, "认证失败: %s",
            ErrorType.INVALID_SMS_CODE, "验证码错误: %s",
            ErrorType.WEAK_PASSWORD, "密码必须包含至少6个字符",
            ErrorType.USER_DISABLED, "用户账户已被禁用",
            ErrorType.PHONE_ALREADY_REGISTERED, "手机号已被注册: %s",
            ErrorType.USERNAME_ALREADY_EXISTS, "用户名已被使用: %s",
            ErrorType.PHONE_NOT_REGISTERED, "手机号未注册: %s",
            ErrorType.INVALID_PHONE_FORMAT, "手机号格式不正确: %s"
    );

    // 构造函数
    public UserException(ErrorType errorType) {
        super(ERROR_MESSAGES.get(errorType));
        this.code = errorType.getCode();
        this.message = ERROR_MESSAGES.get(errorType);
        this.data = null;
    }

    public UserException(ErrorType errorType, String detail) {
        super(String.format(ERROR_MESSAGES.get(errorType), detail));
        this.code = errorType.getCode();
        this.message = String.format(ERROR_MESSAGES.get(errorType), detail);
        this.data = null;
    }

    public UserException(ErrorType errorType, String detail, Object data) {
        super(String.format(ERROR_MESSAGES.get(errorType), detail));
        this.code = errorType.getCode();
        this.message = String.format(ERROR_MESSAGES.get(errorType), detail);
        this.data = data;
    }

    public UserException(String code, String message) {
        super(message);
        this.code = code;
        this.message = message;
        this.data = null;
    }

    // 快速创建方法
    public static UserException userAlreadyExists(String detail) {
        return new UserException(ErrorType.USER_ALREADY_EXISTS, detail);
    }

    public static UserException userNotFound(String detail) {
        return new UserException(ErrorType.USER_NOT_FOUND, detail);
    }

    public static UserException invalidCredentials(String detail) {
        return new UserException(ErrorType.INVALID_CREDENTIALS, detail);
    }

    public static UserException invalidSmsCode(String detail) {
        return new UserException(ErrorType.INVALID_SMS_CODE, detail);
    }

    public static UserException weakPassword() {
        return new UserException(ErrorType.WEAK_PASSWORD);
    }

    public static UserException userDisabled() {
        return new UserException(ErrorType.USER_DISABLED);
    }

    public static UserException phoneAlreadyRegistered(String phone) {
        return new UserException(ErrorType.PHONE_ALREADY_REGISTERED, phone);
    }

    public static UserException usernameAlreadyExists(String username) {
        return new UserException(ErrorType.USERNAME_ALREADY_EXISTS, username);
    }

    public static UserException phoneNotRegistered(String phone) {
        return new UserException(ErrorType.PHONE_NOT_REGISTERED, phone);
    }

    public static UserException invalidPhoneFormat(String phone) {
        return new UserException(ErrorType.INVALID_PHONE_FORMAT, phone);
    }

    // 获取HTTP状态码
    public int getHttpStatus() {
        return switch (code) {
            case "USER_NOT_FOUND", "INVALID_CREDENTIALS", "INVALID_SMS_CODE" -> 401;
            case "USER_ALREADY_EXISTS", "WEAK_PASSWORD", "INVALID_PHONE_FORMAT" -> 400;
            case "USER_DISABLED" -> 403;
            default -> 500;
        };
    }
}
