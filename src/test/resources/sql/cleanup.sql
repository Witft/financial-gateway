-- 测试后清理数据
-- 确保每个测试方法运行前数据库都是干净的

DELETE FROM transaction_record;
DELETE FROM ai_report;
-- 不清理 user 表，保留测试用户
