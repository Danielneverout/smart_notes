package com.example.smartnotes.common;

/**
 * 响应状态码枚举
 */
public enum ResultCode {
    // 成功
    SUCCESS(200, "操作成功"),
    // 失败
    FAIL(500, "操作失败"),
    // 参数错误
    PARAM_ERROR(400, "参数错误"),
    // 未登录
    NOT_LOGIN(401, "未登录"),
    // 权限不足
    NO_PERMISSION(403, "权限不足"),
    // 资源不存在
    NOT_FOUND(404, "资源不存在"),
    // 系统错误
    SYSTEM_ERROR(500, "系统错误");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
    