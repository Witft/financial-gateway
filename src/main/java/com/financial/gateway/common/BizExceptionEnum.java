package com.financial.gateway.common;

/**
 * 业务异常枚举
 * 集中定义项目中常见的业务错误码，便于统一管理和枚举查询。
 */
public enum BizExceptionEnum {

    // ========== 通用错误（1xxx）==========
    PARAM_INVALID(1001, "参数校验失败"),
    FILE_UPLOAD_FAILED(1002, "文件上传失败"),
    FILE_TYPE_NOT_SUPPORTED(1003, "不支持的文件类型，仅支持 CSV/Excel"),

    // ========== 认证相关（2xxx）==========
    TOKEN_MISSING(2001, "Token 为空，请重新登录"),
    TOKEN_INVALID(2002, "Token 无效或已过期"),
    TOKEN_EXPIRED(2003, "Token 已过期，请重新登录"),
    USER_NOT_FOUND(2004, "用户不存在"),
    PASSWORD_ERROR(2005, "密码错误"),

    // ========== 账单业务相关（3xxx）==========
    BILL_PARSE_FAILED(3001, "账单文件解析失败，请检查文件格式"),
    BILL_SAVE_FAILED(3002, "账单保存失败"),
    TRANSACTION_NOT_FOUND(3003, "交易记录不存在"),
    CATEGORY_NOT_FOUND(3004, "分类不存在"),

    // ========== AI 服务相关（4xxx）==========
    AI_SERVICE_UNAVAILABLE(4001, "AI 服务暂不可用，请稍后重试"),
    AI_ANALYSIS_FAILED(4002, "AI 分析失败"),
    AI_RESPONSE_INVALID(4003, "AI 返回格式异常"),

    // ========== 系统错误（5xxx）==========
    SYSTEM_ERROR(5001, "系统异常，请联系管理员"),
    DB_ERROR(5002, "数据库操作异常"),
    DOWNSTREAM_SERVICE_ERROR(5030, "下游服务调用失败");

    private final int code;
    private final String message;

    BizExceptionEnum(int code, String message) {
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
