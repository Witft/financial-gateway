package com.financial.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 财务规划助手 - Spring Boot 网关服务
 *
 * 整体调用链路：
 * Vue3 前端  →  Spring Boot 网关  →  Python FastAPI（数据分析 + AI）
 *
 * 主要职责：
 * 1. 用户认证与请求鉴权（JWT）
 * 2. 账单文件上传、转发 Python 解析、落库 MySQL
 * 3. 聚合多个下游服务（Python）返回结果，统一返回给前端
 */
@SpringBootApplication
public class FinancialGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinancialGatewayApplication.class, args);
    }
}
