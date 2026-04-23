-- H2 数据库初始化脚本（与 MySQL 兼容模式）
-- 测试时由 @Sql 注解自动执行，模拟真实建表

DROP TABLE IF EXISTS transaction_record;
DROP TABLE IF EXISTS ai_report;
DROP TABLE IF EXISTS user;

-- 用户表
CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password_hash VARCHAR(255) NOT NULL COMMENT '密码哈希',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0
);

-- 账单交易记录表
CREATE TABLE transaction_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    trade_time DATETIME NOT NULL COMMENT '交易时间',
    category VARCHAR(50) NOT NULL DEFAULT '其它' COMMENT '分类：餐饮/交通/购物/居住/娱乐/医疗/教育/转账/其它',
    amount DECIMAL(12, 2) NOT NULL COMMENT '金额，正数为收入，负数为支出',
    direction VARCHAR(10) NOT NULL COMMENT 'IN-收入 OUT-支出',
    counterparty VARCHAR(255) COMMENT '交易对方',
    remark VARCHAR(500) COMMENT '备注/摘要',
    source VARCHAR(20) NOT NULL COMMENT '来源：WECHAT/ALIPAY',
    raw_text VARCHAR(1000) COMMENT '原始账单文本',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0,
    INDEX idx_user_id (user_id),
    INDEX idx_trade_time (trade_time),
    INDEX idx_category (category)
);

-- AI 诊断报告表
CREATE TABLE ai_report (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    report_month VARCHAR(7) NOT NULL COMMENT '报告月份，格式：YYYY-MM',
    total_income DECIMAL(12, 2) NOT NULL DEFAULT 0 COMMENT '月总收入',
    total_expense DECIMAL(12, 2) NOT NULL DEFAULT 0 COMMENT '月总支出',
    surplus DECIMAL(12, 2) NOT NULL COMMENT '结余',
    ai_suggestion TEXT COMMENT 'AI 诊断建议（JSON 格式）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0,
    INDEX idx_user_month (user_id, report_month)
);

-- 插入测试用户（密码为 123456 的 SHA-256 哈希）
INSERT INTO user (username, password_hash) VALUES
('test_user', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92');
