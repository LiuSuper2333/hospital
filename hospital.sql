-- =============================================
-- 医院挂号预约系统 - MySQL 数据库初始化脚本
-- =============================================

-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS hospital 
DEFAULT CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE hospital;

-- =============================================
-- 1. 患者表 (user)
-- =============================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '患者ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(MD5加密)',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` VARCHAR(10) COMMENT '性别',
    `age` INT COMMENT '年龄',
    `birth_date` DATE COMMENT '出生日期',
    `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
    `email` VARCHAR(100) COMMENT '邮箱',
    `id_card` VARCHAR(18) COMMENT '身份证号',
    `address` VARCHAR(200) COMMENT '地址',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='患者表';

-- =============================================
-- 2. 管理员表 (admin)
-- =============================================
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '管理员ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(MD5加密)',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `phone` VARCHAR(20) COMMENT '手机号',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- =============================================
-- 3. 科室表 (department)
-- =============================================
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '科室ID',
    `name` VARCHAR(100) NOT NULL UNIQUE COMMENT '科室名称',
    `description` VARCHAR(500) COMMENT '科室描述',
    `status` INT DEFAULT 1 COMMENT '状态(1-启用,0-禁用)',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室表';

-- =============================================
-- 4. 医生表 (doctor)
-- =============================================
DROP TABLE IF EXISTS `doctor`;
CREATE TABLE `doctor` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '医生ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(MD5加密)',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` VARCHAR(10) COMMENT '性别',
    `age` INT COMMENT '年龄',
    `phone` VARCHAR(20) COMMENT '手机号',
    `title` VARCHAR(50) COMMENT '职称',
    `specialty` VARCHAR(200) COMMENT '专长',
    `department_id` BIGINT COMMENT '所属科室ID',
    `status` INT DEFAULT 1 COMMENT '状态(1-启用,0-禁用)',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`department_id`) REFERENCES `department`(`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医生表';

-- =============================================
-- 5. 排班表 (schedule)
-- =============================================
DROP TABLE IF EXISTS `schedule`;
CREATE TABLE `schedule` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '排班ID',
    `doctor_id` BIGINT NOT NULL COMMENT '医生ID',
    `date` DATE NOT NULL COMMENT '排班日期',
    `time_slot` VARCHAR(50) NOT NULL COMMENT '时段(如:上午8:00-12:00)',
    `total_quota` INT NOT NULL COMMENT '总号源数',
    `remaining_quota` INT NOT NULL COMMENT '剩余号源数',
    `status` INT DEFAULT 1 COMMENT '状态(1-有效,0-无效)',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='排班表';

-- =============================================
-- 6. 预约表 (appointment)
-- =============================================
DROP TABLE IF EXISTS `appointment`;
CREATE TABLE `appointment` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '预约ID',
    `user_id` BIGINT NOT NULL COMMENT '患者ID',
    `doctor_id` BIGINT NOT NULL COMMENT '医生ID',
    `schedule_id` BIGINT NOT NULL COMMENT '排班ID',
    `status` INT DEFAULT 0 COMMENT '状态(0-待就诊,1-已就诊,2-已取消)',
    `appointment_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '预约时间',
    `visit_time` DATETIME COMMENT '就诊时间',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`schedule_id`) REFERENCES `schedule`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- =============================================
-- 7. 病历表 (medical_record)
-- =============================================
DROP TABLE IF EXISTS `medical_record`;
CREATE TABLE `medical_record` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '病历ID',
    `appointment_id` BIGINT NOT NULL COMMENT '预约ID',
    `user_id` BIGINT NOT NULL COMMENT '患者ID',
    `doctor_id` BIGINT NOT NULL COMMENT '医生ID',
    `symptoms` TEXT COMMENT '症状描述',
    `diagnosis` TEXT COMMENT '诊断结果',
    `advice` TEXT COMMENT '医嘱',
    `record_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '记录时间',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (`appointment_id`) REFERENCES `appointment`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病历表';

-- =============================================
-- 初始化数据
-- =============================================

-- 管理员账号 (用户名: admin, 密码: 123456)
INSERT INTO `admin` (`username`, `password`, `name`, `phone`) VALUES 
('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', '13800138000');

-- 科室数据
INSERT INTO `department` (`name`, `description`, `status`) VALUES 
('内科', '负责呼吸系统、消化系统、心血管系统等内科疾病的诊治与预防', 1),
('外科', '负责各类外科手术治疗，包括普通外科、骨科、神经外科等', 1),
('妇产科', '负责妇科疾病诊治、孕产妇保健及分娩服务', 1),
('儿科', '负责新生儿、婴幼儿及青少年的常见病、多发病诊治', 1),
('急诊科', '负责各类急症的紧急医疗救治服务', 1),
('眼科', '负责眼部疾病的诊治，包括近视矫正、白内障手术等', 1),
('口腔科', '负责口腔疾病诊治，包括拔牙、补牙、正畸等', 1),
('皮肤科', '负责皮肤疾病诊治，包括皮炎、湿疹、痤疮等', 1);

-- 医生数据 (密码均为: 123456)
INSERT INTO `doctor` (`username`, `password`, `name`, `gender`, `age`, `phone`, `title`, `specialty`, `department_id`, `status`) VALUES 
('doctor1', 'e10adc3949ba59abbe56e057f20f883e', '张建国', '男', 45, '13900139001', '主任医师', '擅长呼吸系统疾病诊治，如肺炎、哮喘、慢性阻塞性肺疾病等', 1, 1),
('doctor2', 'e10adc3949ba59abbe56e057f20f883e', '李秀华', '女', 42, '13900139002', '副主任医师', '擅长消化系统疾病诊治，如胃炎、胃溃疡、肝硬化等', 1, 1),
('doctor3', 'e10adc3949ba59abbe56e057f20f883e', '王志强', '男', 50, '13900139003', '主任医师', '擅长骨科手术，如骨折固定、关节置换、脊柱手术等', 2, 1),
('doctor4', 'e10adc3949ba59abbe56e057f20f883e', '赵雅芳', '女', 38, '13900139004', '主治医师', '擅长妇科疾病诊治，如子宫肌瘤、卵巢囊肿、妇科炎症等', 3, 1),
('doctor5', 'e10adc3949ba59abbe56e057f20f883e', '刘晓明', '女', 35, '13900139005', '主治医师', '擅长儿科常见病诊治，如感冒、发烧、小儿腹泻等', 4, 1),
('doctor6', 'e10adc3949ba59abbe56e057f20f883e', '陈明远', '男', 48, '13900139006', '主任医师', '急诊科主任，擅长各类急症抢救', 5, 1),
('doctor7', 'e10adc3949ba59abbe56e057f20f883e', '孙丽华', '女', 40, '13900139007', '副主任医师', '擅长白内障手术、青光眼治疗', 6, 1),
('doctor8', 'e10adc3949ba59abbe56e057f20f883e', '周伟', '男', 36, '13900139008', '主治医师', '擅长口腔正畸、种植牙', 7, 1),
('doctor9', 'e10adc3949ba59abbe56e057f20f883e', '吴敏', '女', 33, '13900139009', '主治医师', '擅长皮炎、湿疹、痤疮等皮肤病诊治', 8, 1),
('doctor10', 'e10adc3949ba59abbe56e057f20f883e', '郑鹏飞', '男', 43, '13900139010', '副主任医师', '擅长心血管疾病诊治，如高血压、冠心病等', 1, 1);

-- 排班数据（生成未来7天的排班）
INSERT INTO `schedule` (`doctor_id`, `date`, `time_slot`, `total_quota`, `remaining_quota`, `status`) VALUES 
-- 张建国（内科）
(1, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '上午 08:00-12:00', 10, 8, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '下午 14:00-18:00', 10, 10, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '上午 08:00-12:00', 10, 10, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '下午 14:00-18:00', 10, 6, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '上午 08:00-12:00', 10, 10, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '下午 14:00-18:00', 10, 9, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 5 DAY), '上午 08:00-12:00', 10, 10, 1),
(1, DATE_ADD(CURDATE(), INTERVAL 6 DAY), '下午 14:00-18:00', 10, 10, 1),

-- 李秀华（内科）
(2, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '上午 08:00-12:00', 10, 5, 1),
(2, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '下午 14:00-18:00', 10, 10, 1),
(2, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '上午 08:00-12:00', 10, 7, 1),
(2, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '下午 14:00-18:00', 10, 10, 1),
(2, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '上午 08:00-12:00', 10, 8, 1),
(2, DATE_ADD(CURDATE(), INTERVAL 5 DAY), '下午 14:00-18:00', 10, 10, 1),
(2, DATE_ADD(CURDATE(), INTERVAL 6 DAY), '上午 08:00-12:00', 10, 10, 1),

-- 王志强（外科）
(3, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '上午 08:00-12:00', 8, 6, 1),
(3, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '上午 08:00-12:00', 8, 8, 1),
(3, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '上午 08:00-12:00', 8, 5, 1),
(3, DATE_ADD(CURDATE(), INTERVAL 6 DAY), '上午 08:00-12:00', 8, 8, 1),

-- 赵雅芳（妇产科）
(4, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '上午 08:00-12:00', 10, 10, 1),
(4, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '下午 14:00-18:00', 10, 4, 1),
(4, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '上午 08:00-12:00', 10, 10, 1),
(4, DATE_ADD(CURDATE(), INTERVAL 5 DAY), '下午 14:00-18:00', 10, 7, 1),

-- 刘晓明（儿科）
(5, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '下午 14:00-18:00', 15, 12, 1),
(5, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '上午 08:00-12:00', 15, 10, 1),
(5, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '下午 14:00-18:00', 15, 15, 1),
(5, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '上午 08:00-12:00', 15, 13, 1),
(5, DATE_ADD(CURDATE(), INTERVAL 6 DAY), '下午 14:00-18:00', 15, 15, 1),

-- 陈明远（急诊科）
(6, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '上午 08:00-12:00', 20, 20, 1),
(6, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '下午 14:00-18:00', 20, 20, 1),
(6, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '晚上 18:00-21:00', 15, 15, 1),

-- 孙丽华（眼科）
(7, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '上午 08:00-12:00', 10, 8, 1),
(7, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '下午 14:00-18:00', 10, 10, 1),
(7, DATE_ADD(CURDATE(), INTERVAL 5 DAY), '上午 08:00-12:00', 10, 6, 1),

-- 周伟（口腔科）
(8, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '上午 08:00-12:00', 8, 3, 1),
(8, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '下午 14:00-18:00', 8, 8, 1),
(8, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '上午 08:00-12:00', 8, 8, 1),
(8, DATE_ADD(CURDATE(), INTERVAL 6 DAY), '下午 14:00-18:00', 8, 5, 1),

-- 吴敏（皮肤科）
(9, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '下午 14:00-18:00', 10, 10, 1),
(9, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '上午 08:00-12:00', 10, 9, 1),
(9, DATE_ADD(CURDATE(), INTERVAL 5 DAY), '下午 14:00-18:00', 10, 10, 1),

-- 郑鹏飞（内科）
(10, DATE_ADD(CURDATE(), INTERVAL 0 DAY), '下午 14:00-18:00', 10, 7, 1),
(10, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '上午 08:00-12:00', 10, 10, 1),
(10, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '下午 14:00-18:00', 10, 4, 1),
(10, DATE_ADD(CURDATE(), INTERVAL 6 DAY), '上午 08:00-12:00', 10, 10, 1);

-- 示例预约数据
-- 先插入测试患者
INSERT INTO `user` (`username`, `password`, `name`, `gender`, `age`, `phone`, `email`, `address`) VALUES 
('testuser', 'e10adc3949ba59abbe56e057f20f883e', '张三', '男', 30, '13812345678', 'zhangsan@example.com', '北京市朝阳区');

-- 再插入更多测试患者
INSERT INTO `user` (`username`, `password`, `name`, `gender`, `age`, `phone`, `email`, `address`) VALUES 
('patient1', 'e10adc3949ba59abbe56e057f20f883e', '李四', '女', 25, '13812345601', 'lisi@example.com', '上海市浦东新区'),
('patient2', 'e10adc3949ba59abbe56e057f20f883e', '王五', '男', 35, '13812345602', 'wangwu@example.com', '广州市天河区'),
('patient3', 'e10adc3949ba59abbe56e057f20f883e', '赵六', '女', 28, '13812345603', 'zhaoliu@example.com', '深圳市南山区'),
('patient4', 'e10adc3949ba59abbe56e057f20f883e', '钱七', '男', 42, '13812345604', 'qianqi@example.com', '杭州市西湖区');

-- 插入今日的预约数据（doctor1的今日排班是schedule id=1和2）
INSERT INTO `appointment` (`user_id`, `doctor_id`, `schedule_id`, `status`, `appointment_time`) VALUES 
(2, 1, 1, 0, NOW()),  -- 张三 预约 doctor1 今日上午
(3, 1, 1, 0, NOW()),  -- 李四 预约 doctor1 今日上午
(4, 1, 2, 0, NOW()),  -- 王五 预约 doctor1 今日下午
(5, 2, 9, 1, DATE_SUB(NOW(), INTERVAL 1 DAY)),  -- 赵六 已就诊
(2, 5, 34, 2, DATE_SUB(NOW(), INTERVAL 2 DAY));  -- 张三 已取消

-- 示例病历数据
INSERT INTO `medical_record` (`appointment_id`, `user_id`, `doctor_id`, `symptoms`, `diagnosis`, `advice`) VALUES 
(2, 1, 2, '患者主诉：最近一周出现胃部不适，饭后腹胀、反酸，偶有胃痛。', '诊断：慢性胃炎', '医嘱：1. 饮食规律，避免辛辣刺激食物；2. 按时服药，奥美拉唑每日一次，每次1粒；3. 一周后复诊。');

-- =============================================
-- 创建索引优化查询
-- =============================================
CREATE INDEX idx_user_username ON `user`(`username`);
CREATE INDEX idx_doctor_username ON `doctor`(`username`);
CREATE INDEX idx_doctor_department ON `doctor`(`department_id`);
CREATE INDEX idx_schedule_doctor_date ON `schedule`(`doctor_id`, `date`);
CREATE INDEX idx_appointment_user ON `appointment`(`user_id`);
CREATE INDEX idx_appointment_doctor ON `appointment`(`doctor_id`);
CREATE INDEX idx_appointment_status ON `appointment`(`status`);

-- =============================================
-- 执行完成提示
-- =============================================
SELECT '数据库初始化完成！' AS `提示`,
       '管理员账号：admin / 123456' AS `管理员`,
       '测试医生：doctor1 / 123456' AS `医生`,
       '测试患者：testuser / 123456' AS `患者`;
