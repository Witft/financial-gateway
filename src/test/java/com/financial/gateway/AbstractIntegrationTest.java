package com.financial.gateway;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

/**
 * 集成测试基座类
 *
 * 【重要】这是 Harness Engineering（自动化测试基座）的核心基础设施。
 *
 * 使用说明：
 * - 继承此类编写集成测试，JUnit 会在测试开始前自动启动 MySQL 容器，
 *   测试结束后自动销毁。AI 编写测试时必须继承此类。
 *
 * 设计思路：
 * - @ServiceConnection（Spring Boot 3.1+）：自动将容器 JDBC URL/账密注入 Spring 上下文，
 *   替代了之前手动设置 spring.datasource.* 的繁琐方式。
 * - @ActiveProfiles("test")：让 Spring 加载 application-test.yml 配置，
 *   使用 H2 内存数据库（而非真实 MySQL），通过 @Sql 初始化表结构。
 * - 真实 MySQL 容器（被注释的部分）适合需要真实验证数据库行为的场景，
 *   可按需开启。
 *
 * AI 编写集成测试时的标准流程：
 * 1. 创建 XxxIntegrationTest extends AbstractIntegrationTest
 * 2. 使用 @Sql 注解在测试方法执行前插入测试数据 SQL
 * 3. 编写测试代码，调用接口，断言数据库状态
 * 4. 运行 mvn test，Testcontainers 自动拉起容器并执行
 *
 * @see <a href="https://spring.io/blog/2023/06/07/testcontainers-support-in-spring-boot-3-1">Spring Boot 3.1 Testcontainers</a>
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@ActiveProfiles("test")
@Sql(scripts = "/sql/schema.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/sql/cleanup.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
public abstract class AbstractIntegrationTest {

    /**
     * MySQL 测试容器
     * 当需要真实 MySQL 行为（存储过程、触发器、外键约束等）时使用。
     * 日常业务逻辑测试用 H2 即可（H2 兼容 MySQL 语法）。
     *
     * 如需启用，注释掉 @Disabled 即可。
     */
    // @Container
    // @ServiceConnection
    // static MySQLContainer<?> mysqlContainer = new MySQLContainer<>("mysql:8.0.32")
    //         .withDatabaseName("test_financial")
    //         .withUsername("test")
    //         .withPassword("test");
}
