package com.financial.gateway.controller;

import com.financial.gateway.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 账单上传接口集成测试示例
 *
 * 【供 AI 编写测试时参考的示范】
 *
 * 规范：
 * 1. 继承 AbstractIntegrationTest，获得 Testcontainers 支持
 * 2. 使用 TestRestTemplate 发起真实 HTTP 请求（而非 MockMvc）
 * 3. 验证数据库中的实际数据（而非 Mock 桩）
 * 4. 每个测试方法对应一个独立的测试场景
 */
class BillControllerIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void uploadBill_withValidCsv_shouldReturnSuccess() {
        // 准备测试文件
        var fileResource = new ClassPathResource("test-data/sample-wechat-bill.csv");

        // 构建 multipart 请求
        LinkedMultiValueMap<String, Object> params = new LinkedMultiValueMap<>();
        params.add("file", fileResource);
        params.add("source", "WECHAT");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<LinkedMultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(params, headers);

        // 发起请求
        ResponseEntity<String> response = restTemplate.exchange(
                "/api/bills/upload",
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        // 断言响应
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("\"code\":200");
    }

    @Test
    void uploadBill_withEmptyFile_shouldReturnBadRequest() {
        LinkedMultiValueMap<String, Object> params = new LinkedMultiValueMap<>();
        // 不添加 file，表示空文件
        params.add("source", "WECHAT");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<LinkedMultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(params, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                "/api/bills/upload",
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
}
