package com.financial.gateway.common;

import lombok.Getter;

/**
 * 业务异常
 *
 * 抛出此异常表示业务校验不通过（如参数错误、状态异常等）。
 * GlobalExceptionHandler 会捕获并统一返回 { code, message } 格式。
 */
@Getter
public class BizException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** 业务错误码 */
    private final int code;

    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BizException(BizExceptionEnum bizExceptionEnum) {
        super(bizExceptionEnum.getMessage());
        this.code = bizExceptionEnum.getCode();
    }

    // ==================== 常用快捷工厂方法 ====================

    public static BizException badRequest(String message) {
        return new BizException(400, message);
    }

    public static BizException unauthorized(String message) {
        return new BizException(401, message);
    }

    public static BizException forbidden(String message) {
        return new BizException(403, message);
    }

    public static BizException notFound(String message) {
        return new BizException(404, message);
    }

    public static BizException serverError(String message) {
        return new BizException(500, message);
    }

    public static BizException downstreamError(String message) {
        // 下游服务（Python）调用失败
        return new BizException(503, "下游服务异常: " + message);
    }
}
