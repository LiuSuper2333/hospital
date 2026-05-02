-- 更新数据库脚本 - 添加birth_date字段
USE hospital;

-- 为user表添加birth_date字段
ALTER TABLE `user` ADD COLUMN `birth_date` DATE COMMENT '出生日期' AFTER `age`;