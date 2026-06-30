package com.recruitingwebsite.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一响应码 + 提示信息 枚举封装
 */
@Getter
public enum ResultCodeEnum {

    SUCCESS(200, "操作成功"),
    FAIL(500, "服务器异常"),

    // 登录相关
    NOT_LOGIN(401, "未登录，请先登录"),
    LOGIN_EXPIRE(401, "登录已过期，请重新登录"),
    USER_ERROR(401, "账号或密码错误"),

    // 权限
    NO_AUTH(403, "权限不足"),
    NO_PERMISSION(403, "无权操作"),
    // 参数
    PARAM_ERROR(400, "参数非法"),
    // 业务错误
    NOT_FOUND(404, "资源不存在"),
    OPERATION_FAILED(500, "操作失败");

    private final Integer code;
    private final String msg;

    ResultCodeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

}