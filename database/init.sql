-- Create database if not exists
SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS checkin_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE checkin_db;

-- Users table will be created by Hibernate automatically, but we can seed data here
-- Note: Assuming Hibernate ddl-auto is 'update', we rely on Java to create schema first or we must define it here.
-- To be safe and meet '開箱即用' with seed data, it's better to let Hibernate create schema or define it fully.
-- Given the requirement for '100% containerized' and 'seed data', prompt suggests full complete system.
-- However, since I haven't written the Java entity yet, exact table structure depends on it.
-- But for a "seed" script running at init, I usually need the tables.
-- Alternatively, I can just insert data if tables exist (but they won't on fresh start).
-- BETTER APPROACH: Use Spring Boot to load data.sql or import.sql?
-- NO, instructions say "init.sql" in docker volume. This runs BEFORE Spring Boot starts if the volume is empty.
-- So I MUST define the schema here to guarantee seed data works.

DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `role` varchar(20) NOT NULL,
  `full_name` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Seed Data (Password needs to be hashed, assuming simple '123456' for now or BCrypt later)
-- For this "init" stage, I'll put placeholders. The Java app should handle hashing.
-- Actually, to make it "works out of the box", I'll use a known bcrypt hash for '123456'.
-- $2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOcd7qa8q.F2.  (This is '123456' using BCrypt)

INSERT INTO `users` (`username`, `password`, `role`, `full_name`) VALUES 
('admin', '$2b$10$H7CaBSbz47dHtzpMWfZBnuDHo.pheSGWgy4y75XwtEAuuU1kVd2yi', 'ADMIN', '管理员'),
('user', '$2b$10$Apeb.Yk7dqJBAcuOC.Ncn.xLpZipJ2s7dQUbCc3nSr1CCqZqqcgla', 'STUDENT', '普通用户');

DROP TABLE IF EXISTS `courses`;
CREATE TABLE `courses` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `courses` (`name`, `description`) VALUES 
('Java程序设计', '深入学习Java核心技术与Spring架构'),
('Vue前端开发', '掌握现代前端开发框架Vue.js与WindiCSS');

-- We will let Hibernate manage complex relationships (like check_records) or add them later.
-- This basic seed is enough to log in and see data.
