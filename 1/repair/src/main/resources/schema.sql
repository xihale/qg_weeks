-- 创建数据库
CREATE DATABASE IF NOT EXISTS repair_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE repair_db;

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    account VARCHAR(50) NOT NULL UNIQUE COMMENT '账号',
    hashed_password VARCHAR(255) NOT NULL COMMENT '哈希密码',
    phone_number VARCHAR(20) COMMENT '手机号',
    role TINYINT NOT NULL COMMENT '角色: 1-学生, 2-维修人员',
    building VARCHAR(50) COMMENT '楼栋 (例如: A1)',
    room VARCHAR(50) COMMENT '房间号 (例如: 101)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 报修单表
CREATE TABLE IF NOT EXISTS repair_order (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_account VARCHAR(50) NOT NULL COMMENT '发起学生账号',
    device_type VARCHAR(100) NOT NULL COMMENT '设备类型 (例如: 空调/水管等)',
    description TEXT COMMENT '问题描述',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '状态: 0-待处理, 1-处理中, 2-已完成, 3-已取消',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_student_account (student_account)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报修单表';
