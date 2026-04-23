# billing_context.md - 账单业务上下文

## 业务场景

用户上传微信/支付宝的 CSV 账单文件，系统自动解析分类，生成月度消费报告和 AI 诊断建议。

## 数据来源

### 微信支付账单 CSV 格式
- 交易时间、交易类型（收入/支出）、交易对方、金额、备注
- 编码：UTF-8
- 关键字段：支付类型、收/支、金额、交易对方、备注

### 支付宝账单 CSV 格式
- 交易时间、交易对方、金额（正=收/负=支）、备注
- 编码：GBK（需要特殊处理，已在 Python 端处理）
- 关键字段：金额、收/支类型

## Python FastAPI 解析接口

**端点**：`POST /api/parse-bill`
**请求**：multipart/form-data，字段 `file`（CSV 文件）+ `source`（WECHAT | ALIPAY）
**响应**：
```json
{
  "success": true,
  "transactions": [
    {
      "tradeTime": "2026-01-15 14:32:00",
      "category": "餐饮",
      "amount": -45.50,
      "direction": "OUT",
      "counterparty": "星巴克",
      "remark": "下午茶",
      "source": "WECHAT"
    }
  ]
}
```

## Spring Boot 流转逻辑

```
1. 接收 MultipartFile
2. 校验文件类型（.csv）
3. 校验文件大小（< 10MB）
4. 通过 WebClient 透传文件给 Python /api/parse-bill
5. 解析 Python 返回的 JSON
6. 批量插入 transaction_record 表（按 UserID 隔离）
7. 返回 { code: 200, data: { count: N } }
```

## 分类逻辑（Python 端）

Python 服务使用关键词匹配进行分类：
- **餐饮**：食堂、餐厅、咖啡、星巴克、麦当劳、肯德基
- **交通**：打车、地铁、公交、停车
- **购物**：京东、淘宝、拼多多
- **居住**：房租、水电
- **娱乐**：电影、游戏、视频会员
- **医疗**：药店、医院
- **教育**：学费、课程
- **转账**：转账、微信转账、支付宝转账
- **其它**：未匹配到关键词的记录

## 常见错误处理

| 错误场景 | 错误码 | 处理方式 |
|----------|--------|----------|
| 文件为空 | 1002 | 返回 "文件不能为空" |
| 文件类型不支持 | 1003 | 仅允许 .csv |
| Python 解析失败 | 3001 | 透传 Python 的错误信息 |
| 金额格式异常 | 3001 | Python 返回解析错误 |
| 用户未登录 | 2001 | JWT Token 缺失 |

## 字段约束（MySQL）

```sql
category VARCHAR(50) NOT NULL DEFAULT '其它'
direction VARCHAR(10) NOT NULL  -- 'IN' 或 'OUT'
amount DECIMAL(12,2) NOT NULL   -- 正数=收入，负数=支出
source VARCHAR(20) NOT NULL      -- 'WECHAT' 或 'ALIPAY'
```
