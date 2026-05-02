CREATE DATABASE IF NOT EXISTS hospital DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE hospital;

DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '患者ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` VARCHAR(10) COMMENT '性别',
    `age` INT COMMENT '年龄',
    `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
    `email` VARCHAR(100) COMMENT '邮箱',
    `id_card` VARCHAR(18) COMMENT '身份证号',
    `address` VARCHAR(200) COMMENT '地址',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='患者表';

DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '管理员ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `phone` VARCHAR(20) COMMENT '手机号',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

DROP TABLE IF EXISTS `department`;
CREATE TABLE `department` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '科室ID',
    `name` VARCHAR(100) NOT NULL UNIQUE COMMENT '科室名称',
    `description` VARCHAR(500) COMMENT '科室描述',
    `status` INT DEFAULT 1 COMMENT '状态(1-启用,0-禁用)',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室表';

DROP TABLE IF EXISTS `doctor`;
CREATE TABLE `doctor` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '医生ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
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
    FOREIGN KEY (`department_id`) REFERENCES `department`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医生表';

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
    FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='排班表';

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
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`),
    FOREIGN KEY (`schedule_id`) REFERENCES `schedule`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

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
    FOREIGN KEY (`appointment_id`) REFERENCES `appointment`(`id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`doctor_id`) REFERENCES `doctor`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病历表';

INSERT INTO `admin` (`username`, `password`, `name`, `phone`) VALUES ('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', '13800138000');

INSERT INTO `department` (`name`, `description`) VALUES 
('内科', '负责呼吸系统、消化系统等内科疾病的诊治'),
('外科', '负责手术治疗各类外科疾病'),
('妇产科', '负责妇科和产科相关疾病诊治及孕产妇保健'),
('儿科', '负责儿童常见病、多发病的诊治'),
('急诊科', '负责紧急医疗救治服务'),
('眼科', '负责眼科疾病的诊治'),
('口腔科', '负责口腔疾病的诊治'),
('皮肤科', '负责皮肤疾病的诊治');

INSERT INTO `doctor` (`username`, `password`, `name`, `gender`, `age`, `phone`, `title`, `specialty`, `department_id`) VALUES 
('doctor1', 'e10adc3949ba59abbe56e057f20f883e', '张医生', '男', 45, '13900139001', '主任医师', '擅长呼吸系统疾病诊治', 1),
('doctor2', 'e10adc3949ba59abbe56e057f20f883e', '李医生', '女', 42, '13900139002', '副主任医师', '擅长消化系统疾病诊治', 1),
('doctor3', 'e10adc3949ba59abbe56e057f20f883e', '王医生', '男', 50, '13900139003', '主任医师', '擅长骨科手术', 2),
('doctor4', 'e10adc3949ba59abbe56e057f20f883e', '赵医生', '女', 38, '13900139004', '主治医师', '擅长妇科疾病诊治', 3),
('doctor5', 'e10adc3949ba59abbe56e057f20f883e', '刘医生', '女', 35, '13900139005', '主治医师', '擅长儿科常见病诊治', 4);

INSERT INTO `schedule` (`doctor_id`, `date`, `time_slot`, `total_quota`, `remaining_quota`) VALUES 
(1, '2026-05-01', '上午 08:00-12:00', 10, 8),
(1, '2026-05-01', '下午 14:00-18:00', 10, 10),
(1, '2026-05-02', '上午 08:00-12:00', 10, 10),
(2, '2026-05-01', '上午 08:00-12:00', 10, 5),
(2, '2026-05-02', '下午 14:00-18:00', 10, 10),
(3, '2026-05-01', '上午 08:00-12:00', 8, 6),
(4, '2026-05-02', '上午 08:00-12:00', 10, 10),
(5, '2026-05-01', '下午 14:00-18:00', 15, 12);

INSERT INTO `user` (`username`, `password`, `name`, `gender`, `age`, `phone`, `email`, `id_card`, `address`) VALUES
('patient1', 'e10adc3949ba59abbe56e057f20f883e', '张三', '男', 30, '13800138001', 'zhangsan@example.com', '110101199001011234', '北京市朝阳区'),
('patient2', 'e10adc3949ba59abbe56e057f20f883e', '李四', '女', 28, '13800138002', 'lisi@example.com', '110101199201022345', '北京市海淀区');