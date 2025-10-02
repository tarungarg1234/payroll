CREATE DATABASE IF NOT EXISTS payrollsystem_final;
USE payrollsystem_final;
CREATE TABLE IF NOT EXISTS employees (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100),
    contact VARCHAR(20),
    salary DOUBLE
);
CREATE TABLE IF NOT EXISTS attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id VARCHAR(50),
    date DATE,
    status VARCHAR(1)
);
CREATE TABLE IF NOT EXISTS payslips (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id VARCHAR(50),
    month VARCHAR(7),
    gross DOUBLE,
    deductions DOUBLE,
    net DOUBLE
);
