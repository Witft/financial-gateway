# project_rules.md - 项目索引清单

## 项目概述

**财务规划助手**是一个前后端分离的全栈 AI 应用：
- **Vue3 前端**：`financial-assistant-web`（code_space 下独立项目）
- **Spring Boot 网关**：`financial-gateway`（当前项目）
- **Python FastAPI 数据服务**：`financial-analysis`（code_space 下独立项目）

## 整体数据流

```
用户上传账单（CSV）
       ↓
Vue3 前端（收集文件）
       ↓ HTTP POST /api/bills/upload
Spring Boot 网关（financial-gateway）
       ↓ 透传文件 + UserID
Python FastAPI（financial-analysis）
       ↓ JSON 解析结果
Spring Boot 网关（落库 MySQL + 组装响应）
       ↓
Vue3 前端（展示 Dashboard + AI 诊断）
```

## 模块与接口对照

| 模块 | 接口 | 说明 |
|------|------|------|
| 账单上传 | `POST /api/bills/upload` | 接收 CSV，透传 Python，存 MySQL |
| 账单查询 | `GET /api/transactions` | 分页查询，支持分类/时间筛选 |
| 分类修改 | `PATCH /api/transactions/{id}/category` | 用户纠正 AI 分类错误 |
| AI 诊断 | `POST /api/diagnostics/analyze` | 汇总数据 → Python AI → 返回建议 |
| 用户认证 | `POST /api/auth/login` | JWT 登录 |

## 关键设计决策

### 数据库选型
- **生产**：MySQL 8.0（ECS 部署）
- **测试**：H2 内存数据库（Testcontainers + @Sql 建表）

### 下游服务调用
- 使用 Spring Boot 3 的 **WebClient**（响应式 HTTP 客户端）调用 Python FastAPI
- Python 服务地址配置在 `spring.python-api.base-url`
- 超时时间 `spring.python-api.timeout`（默认 30 秒）

### 测试策略
- **单元测试**：使用 @MockBean + Mockito（Controller 层）
- **集成测试**：继承 `AbstractIntegrationTest`，自动获得 Testcontainers 支持
- **测试规范**：涉及数据库写操作的测试必须使用集成测试，不能 Mock

## 关键文件路径

| 文件 | 用途 |
|------|------|
| `common/Result.java` | 统一响应体 |
| `common/GlobalExceptionHandler.java` | 全局异常处理 |
| `common/BizExceptionEnum.java` | 业务错误码枚举 |
| `AbstractIntegrationTest.java` | Testcontainers 基座 |
| `config/WebClientConfig.java` | HTTP Client 配置 |

## 技术栈版本

- Java：17+
- Spring Boot：3.2.5
- MyBatis-Plus：3.5.6
- MySQL：8.0
- Testcontainers：1.19.7
- springdoc-openapi：2.5.0
