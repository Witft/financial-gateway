package com.financial.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

/**
 * WebClient 配置
 *
 * 用于调用下游 Python FastAPI 服务。
 * Spring Boot 3 主推 WebClient（响应式、非阻塞），替代 RestTemplate。
 *
 * 【模块四会进一步封装为 HTTP Interface 声明式调用，这里先铺好基础设施】
 */
@Configuration
public class WebClientConfig {

    @Value("${spring.python-api.base-url}")
    private String pythonApiBaseUrl;

    @Value("${spring.python-api.timeout}")
    private int timeoutMs;

    @Bean
    public WebClient pythonApiWebClient() {
        HttpClient httpClient = HttpClient.create()
                .responseTimeout(Duration.ofMillis(timeoutMs));

        return WebClient.builder()
                .baseUrl(pythonApiBaseUrl)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                // 默认请求头
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("Accept", "application/json")
                .build();
    }
}
