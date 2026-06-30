package com.recruitingwebsite.domain;

import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.enums.ResultCodeEnum;
import lombok.Data;
import org.slf4j.MDC;

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    public Result(ResultCodeEnum codeEnum, T data) {
        this.code = codeEnum.getCode();
        this.msg = codeEnum.getMsg();
        this.data = data;
    }

    /**
     * 创建一个无数据的成功结果
     */
    public static Result<Void> ok() {
        return new Result<Void>(ResultCodeEnum.SUCCESS, null);
    }

    /**
     * 创建一个有数据的成功结果
     */
    public static <T> Result<T> ok(T data) {
        return new Result<>(ResultCodeEnum.SUCCESS, data);
    }

    public static <T> Result<T> ok(T data, String msg) {
        return new Result<>(ResultCodeEnum.SUCCESS.getCode(), msg, data);
    }
    /**
     * 创建一个完全定制的成功结果
     */
    public static <T> Result<T> ok(Integer code, String msg, T data) {
        return new Result<>(code,msg,data);
    }

    /**
     * 创建一个有数据的失败结果
     */
    public static <T> Result<T> error(ResultCodeEnum codeEnum,T data) {
        return new Result<>(codeEnum, data);
    }
    /**
     * 创建一个完全定制的失败结果
     */
    public static <T> Result<T> error(Integer code, String msg, T data) {
        return new Result<>(code,msg,data);
    }

}
