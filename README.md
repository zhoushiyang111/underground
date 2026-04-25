# 煤矿下井打卡系统

一个基于 **Vue3 + Spring Boot** 的小型演示项目，不使用数据库，所有数据保存在服务内存中（重启后清空）。

## 技术栈

- 后端：Spring Boot 3
- 前端：Vue3（CDN 方式）
- 存储：内存列表（无数据库）

## 功能

- 下井打卡
- 出井打卡
- 查看全部打卡记录
- 防止同一工号重复下井

## 运行方式

### 1. 启动后端

在项目根目录执行：

```bash
mvn spring-boot:run
```

### 2. 访问系统

启动成功后打开：

http://localhost:8080

## 接口说明

- `POST /api/checkin/down`：下井打卡
- `POST /api/checkin/up/{workerNo}`：出井打卡
- `GET /api/checkin/records`：查询所有打卡记录
