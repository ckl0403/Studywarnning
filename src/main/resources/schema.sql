-- H2 内存库启动时自动执行（MySQL 模式下运行）
-- 注意：表名没用 user，因为 USER 是 H2 的保留字，会建表失败
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS score;
DROP TABLE IF EXISTS attendance;
DROP TABLE IF EXISTS warning_record;
DROP TABLE IF EXISTS help_log;

-- 学生表
CREATE TABLE student (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_no VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(50) NOT NULL,
    grade VARCHAR(20),
    major VARCHAR(100),
    class_name VARCHAR(100),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 成绩表
CREATE TABLE score (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    course_name VARCHAR(100),
    credit INT,
    score_value DECIMAL(5,2),
    semester VARCHAR(30),
    is_fail BOOLEAN DEFAULT false
);

-- 缺勤记录
CREATE TABLE attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    absent_date DATE,
    reason VARCHAR(100)
);

-- 预警记录
CREATE TABLE warning_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    level VARCHAR(20),
    reason TEXT,
    suggestion TEXT,
    status VARCHAR(20) DEFAULT '待跟进',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 帮扶日志
CREATE TABLE help_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    warning_id BIGINT,
    content TEXT,
    operator VARCHAR(50),
    follow_time TIMESTAMP
);
