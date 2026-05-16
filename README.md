# 智能签到系统 (Intelligent Check-in System)

本项目是一个进阶版智能签到系统，基于 Spring Boot 2.7 (JDK 11) 和 Vue 3 + WindiCSS 开发，完整支持容器化部署。

## 项目特性

- **前后端分离架构**：现代化开发模式。
- **JWT 安全认证**：基于 Token 的用户身份验证。
- **角色权限控制 (RBAC)**：区分管理员与普通用户权限。
- **智能签到流程**：包含签到码生成、验证与实时统计。
- **全容器化部署**：一键启动，内置 MySQL 数据库自动初始化。
- **高颜值 UI**：基于 WindiCSS 的响应式现代设计。

## 快速启动

### 依赖环境
- Docker
- Docker Compose

### 启动步骤
1. 在项目根目录下运行：
   ```bash
   docker compose up --build -d
   ```
2. 等待容器启动完成。

### 访问入口
- **前端页面**：[http://localhost:3646](http://localhost:3646)
- **后端接口**：[http://localhost:8646/api](http://localhost:8646/api)
- **数据库**：`localhost:33646` (用户名: root, 密码: root)

## 默认账号
- **管理员**: `admin` / `admin123`
- **普通用户**: `user` / `user123`

## 技术栈
- **后端**: Spring Boot 2.7, JDK 11, Spring Data JPA, JWT, MySQL 8.0
- **前端**: Vue 3, Vite, Axios, WindiCSS
- **运维**: Docker, Docker Compose, Nginx

## 项目结构
- `backend/`: Spring Boot Maven 项目。
- `frontend/`: Vue 3 前端项目。
- `database/`: 包含 `init.sql` 数据库初始脚本。
- `docker-compose.yml`: 服务编排配置。
