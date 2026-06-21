package com.stock.common.exception;

import lombok.Getter;

/**
 * 错误码枚举
 *
 * @author stock-team
 */
@Getter
public enum ErrorCode {

    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "无访问权限"),
    NOT_FOUND(404, "请求资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不允许"),
    INTERNAL_ERROR(500, "系统内部错误"),
    BUSINESS_ERROR(600, "业务异常"),
    DATA_NOT_FOUND(601, "数据不存在"),
    DATA_ALREADY_EXISTS(602, "数据已存在"),

    PARAM_INVALID(1001, "参数校验失败"),
    PARAM_MISSING(1002, "缺少必要参数"),

    REMOTE_CALL_ERROR(2001, "远程调用失败"),
    DATA_PARSE_ERROR(2002, "数据解析失败"),

    STOCK_DATA_FETCH_ERROR(3001, "股票数据获取失败"),
    NEWS_DATA_FETCH_ERROR(3002, "新闻数据获取失败");

    private final Integer code;
    private final String message;

    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
