# 宠物健康档案与在线咨询预警微服务平台

一个基于 **Spring Boot + Spring Cloud Gateway + Nacos + MyBatis-Plus + MySQL + Vue3** 的宠物健康管理平台。  
系统面向普通宠物主人，提供宠物档案管理、健康记录管理、预警提醒、AI 问诊、LBS 周边服务、个人中心数据可视化等功能。

---

## 1. 项目简介

本项目采用前后端分离 + 微服务架构：

- **前端**：Vue3 + JavaScript + Vite + Element Plus + ECharts
- **后端**：Spring Boot + Spring Cloud Gateway + Nacos + MyBatis-Plus + MySQL
- **服务治理**：Nacos（服务注册与配置管理）
- **数据库**：MySQL
- **缓存/扩展**：Redis（已预留，可用于验证码、登录状态等扩展）
- **地图服务**：高德地图（LBS 搜索与路线规划）
- **AI 问诊**：接入大模型 API（通过独立微服务进行封装）

---

## 2. 主要功能

### 已实现功能

- 用户注册 / 登录 / JWT 鉴权
- 宠物档案管理
  - 新增宠物
  - 查询宠物列表
  - 修改宠物信息
  - 删除宠物
- 健康记录管理
  - 体重记录：新增、修改、删除
  - 疫苗记录：新增、修改、删除
  - 驱虫记录：新增、修改、删除
  - 体重记录变更后自动同步更新宠物档案中的 `weight`
- 提醒服务
  - 扫描未来到期的疫苗 / 驱虫记录
  - 生成提醒
  - 提醒列表查询
  - 标记已读
- AI 问诊
  - 选择宠物
  - 输入症状
  - 调用大模型生成建议
  - 保存问诊历史
- LBS 周边服务
  - 搜索宠物医院 / 宠物店
  - 地图展示搜索结果
  - 浏览器定位优先，IP 定位兜底
  - 路径规划与预计耗时显示
- 个人中心
  - 数据统计卡片
  - 健康记录分布图
  - AI 问诊趋势图
  - 最新体重可视化

---

## 3. 项目结构

```text
pet-health-platform/
├── backend/                        # 后端微服务父工程
│   ├── pom.xml
│   ├── pet-common/                # 公共模块（统一返回、JWT工具等）
│   ├── pet-gateway/               # 网关服务
│   ├── pet-auth-service/          # 认证服务（注册/登录/JWT）
│   ├── pet-core-service/          # 核心业务服务（宠物档案、健康记录、个人中心统计）
│   ├── pet-alert-service/         # 提醒服务
│   ├── pet-ai-service/            # AI 问诊服务
│   └── pet-lbs-service/           # LBS 周边服务
│
├── frontend/                      # 前端工程
│   └── pet-health-frontend/
│       ├── src/
│       │   ├── api/               # 前端接口封装
│       │   ├── components/        # 公共组件
│       │   ├── router/            # 路由
│       │   ├── utils/             # 工具类
│       │   └── views/             # 页面
│       ├── package.json
│       └── vite.config.js
│
├── sql/                           # 数据库脚本（可自行建立）
└── README.md

```

## 4. 微服务说明

### 4.1 pet-gateway

网关服务，统一对外暴露接口，负责请求转发。

默认端口：

```text
8088

```

### 4.2 pet-auth-service

认证服务，负责：

- 用户注册
- 用户登录
- 当前用户信息获取

默认端口：

```text
8081
```

### 4.3 pet-core-service

核心业务服务，负责：

- 宠物档案
- 健康记录
- 个人中心统计

默认端口：

```text
8082
```

### 4.4 pet-alert-service

提醒服务，负责：

- 提醒生成
- 提醒列表
- 已读状态变更

默认端口：

```text
8083
```

### 4.5 pet-ai-service

AI 问诊服务，负责：

- 调用大模型
- 保存问诊历史

默认端口：

```text
8084
```

### 4.6 pet-lbs-service

LBS 周边服务，负责：

- 宠物医院 / 宠物店搜索
- IP 定位兜底
- 路径规划

默认端口：

```text
8085
```

---

## 5. 开发环境要求

建议环境：

- JDK 17
- Maven 3.9+
- Node.js 18+
- MySQL 8.x
- Nacos 3.x
- Redis（可选，但建议安装）
- IDEA（后端）
- VS Code（前端）

---

## 6. 后端启动方式

### 6.1 启动 Nacos

确保 Nacos 已正确安装并启动。

如果使用本地 standalone 模式：

```bash
startup.cmd -m standalone
```

或：

```bash
sh startup.sh -m standalone
```

> 注意：本项目中 Nacos 配置地址请根据你本机实际情况调整。
> 如果你当前环境中使用的是 `localhost:8080`，请保持各服务配置一致。
> 如果你部署的是标准默认端口，也可改成 `localhost:8848`。
> **我的电脑上是localhost:8848**

---

### 6.2 启动 MySQL

确保 MySQL 服务已启动。

---

### 6.3 启动 Redis（可选）

如果认证模块里启用了 Redis，请确保 Redis 已启动。

---

### 6.4 按顺序启动各微服务

建议启动顺序如下：

1. `pet-auth-service`
2. `pet-core-service`
3. `pet-alert-service`
4. `pet-ai-service`
5. `pet-lbs-service`
6. `pet-gateway`

在 IDEA 中分别运行各模块启动类：

- `PetAuthApplication`
- `PetCoreApplication`
- `PetAlertApplication`
- `PetAiApplication`
- `PetLbsApplication`
- `PetGatewayApplication`

---

## 7. 前端启动方式

进入前端目录：

```bash
cd frontend/pet-health-frontend
```

安装依赖：

```bash
npm install
```

启动开发服务器：

```bash
npm run dev
```

默认访问地址：

```text
http://localhost:5173
```

---

## 8. 前后端联调说明

前端通过 Vite 代理访问网关，示例配置如下：

```js
server: {
  port: 5173,
  proxy: {
    '/api': {
      target: 'http://localhost:8088',
      changeOrigin: true,
      rewrite: (path) => path.replace(/^\/api/, '')
    }
  }
}
```

因此前端访问：

```text
/api/auth/login
```

会被代理到：

```text
http://localhost:8088/auth/login
```

---

## 9. 数据库创建

先创建数据库：

```sql
CREATE DATABASE IF NOT EXISTS pet_platform DEFAULT CHARACTER SET utf8mb4;
USE pet_platform;
```

---

## 10. 数据表创建 SQL

请依次执行以下 SQL。

### 10.1 用户表

```sql
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(50),
    phone VARCHAR(20),
    email VARCHAR(100),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### 10.2 宠物档案表

```sql
CREATE TABLE IF NOT EXISTS pet_info (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    name VARCHAR(50) NOT NULL,
    species VARCHAR(30),
    breed VARCHAR(50),
    gender VARCHAR(10),
    birth_date DATE,
    weight DECIMAL(10,2),
    medical_history TEXT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### 10.3 体重记录表

```sql
CREATE TABLE IF NOT EXISTS pet_weight_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pet_id BIGINT NOT NULL,
    record_date DATE NOT NULL,
    weight DECIMAL(10,2) NOT NULL,
    remark VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 10.4 疫苗记录表

```sql
CREATE TABLE IF NOT EXISTS pet_vaccine_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pet_id BIGINT NOT NULL,
    vaccine_name VARCHAR(100) NOT NULL,
    record_date DATE NOT NULL,
    next_date DATE,
    remark VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 10.5 驱虫记录表

```sql
CREATE TABLE IF NOT EXISTS pet_deworm_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pet_id BIGINT NOT NULL,
    deworm_type VARCHAR(50) NOT NULL,
    record_date DATE NOT NULL,
    next_date DATE,
    remark VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 10.6 提醒表

```sql
CREATE TABLE IF NOT EXISTS alert_message (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    pet_id BIGINT NOT NULL,
    alert_type VARCHAR(30) NOT NULL,
    title VARCHAR(100) NOT NULL,
    content VARCHAR(255) NOT NULL,
    related_date DATE,
    is_read TINYINT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 10.7 AI 问诊记录表

```sql
CREATE TABLE IF NOT EXISTS ai_consult_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    pet_id BIGINT NOT NULL,
    pet_name VARCHAR(50),
    symptom_text TEXT NOT NULL,
    ai_response TEXT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

---

## 11. 初始化示例数据

为了方便测试，可插入以下示例数据。

### 11.1 用户数据

```sql
INSERT INTO sys_user (username, password, nickname, phone, email)
VALUES
('test001', '123456', '测试用户', '18800000000', 'test001@example.com');
```

### 11.2 宠物数据

```sql
INSERT INTO pet_info (user_id, name, species, breed, gender, birth_date, weight, medical_history)
VALUES
(1, '小白', '猫', '英短', '母', '2023-05-01', 4.20, '无重大病史'),
(1, '旺财', '狗', '金毛', '公', '2022-08-12', 18.50, '小时候有轻微肠胃敏感');
```

### 11.3 体重记录

```sql
INSERT INTO pet_weight_record (pet_id, record_date, weight, remark)
VALUES
(1, '2026-04-01', 4.10, '状态正常'),
(1, '2026-04-15', 4.20, '食欲良好'),
(2, '2026-04-10', 18.20, '春季体检前');
```

### 11.4 疫苗记录

```sql
INSERT INTO pet_vaccine_record (pet_id, vaccine_name, record_date, next_date, remark)
VALUES
(1, '三联疫苗', '2026-04-10', '2027-04-10', '年度接种'),
(2, '狂犬疫苗', '2026-03-20', '2027-03-20', '常规接种');
```

### 11.5 驱虫记录

```sql
INSERT INTO pet_deworm_record (pet_id, deworm_type, record_date, next_date, remark)
VALUES
(1, '体内驱虫', '2026-04-01', '2026-07-01', '按时驱虫'),
(2, '体外驱虫', '2026-04-05', '2026-05-05', '喷剂护理');
```

### 11.6 提醒示例

```sql
INSERT INTO alert_message (user_id, pet_id, alert_type, title, content, related_date, is_read)
VALUES
(1, 1, 'VACCINE', '疫苗到期提醒', '宠物【小白】的疫苗即将到期，请及时安排接种。', '2027-04-10', 0),
(1, 2, 'DEWORM', '驱虫到期提醒', '宠物【旺财】的驱虫即将到期，请及时安排驱虫。', '2026-05-05', 0);
```

### 11.7 AI 问诊历史示例

```sql
INSERT INTO ai_consult_record (user_id, pet_id, pet_name, symptom_text, ai_response)
VALUES
(1, 1, '小白', '最近两天食欲下降，精神一般，偶尔轻微腹泻',
'建议先观察饮食和精神状态，如持续加重请尽快线下就医。'),
(1, 2, '旺财', '最近外出后频繁抓挠，疑似皮肤不适',
'建议检查皮肤是否有红点、寄生虫或过敏情况，必要时前往宠物医院。');
```

具体的结果如图所示：
![alt text](image.png)

---

## 12. Nacos 配置说明

### 12.1 微服务配置结果

![alt text](image-1.png)

### 12.2 AI 服务配置（示例）

Data ID：

```text
pet-ai-service.yaml
```

内容示例：

```yaml
ai:
  base-url: https://dashscope.aliyuncs.com/compatible-mode/v1
  api-key: 你的大模型APIKey
  model: qwen-plus
  temperature: 0.2
  system-prompt: |
    你是一个宠物健康咨询助手。
    只能提供宠物健康管理建议和就医建议，不能伪装成执业兽医诊断结论。
```

结果示例：
![alt text](image-2.png)

![alt text](image-3.png)

### 12.2 LBS 服务配置（示例）

Data ID：

```text
pet-lbs-service.yaml
```

内容示例：

```yaml
amap:
  web-key: 你的高德Web服务Key
```

结果示例：
![alt text](image-4.png)

> 前端地图展示使用的是 **高德 JS Key**，后端搜索与路线规划使用的是 **高德 Web 服务 Key**。两者不是同一个 key。

---

## 13. 测试账号

如果你执行了上面的初始化数据，可以直接使用：

```text
用户名：test001
密码：123456
```

进行登录测试。

---

## 14. 常见问题

### 14.1 前端登录后页面打不开

请检查：

- 网关是否已启动
- 前端代理地址是否正确
- `/auth/login` 是否能通过网关访问

### 14.2 Nacos 中服务已注册但 gateway 返回 503

通常是：

- 服务注册 IP 错误（Windows 多网卡环境常见）
- 建议在 `application.yml` 中显式配置：

```yaml
spring:
  cloud:
    nacos:
      discovery:
        ip: 127.0.0.1
```

### 14.3 高德搜索返回 `INVALID_USER_KEY`

说明：

- 使用了错误的高德 key
- 或者把 JS Key 用到了 Web 服务接口
- 后端 `pet-lbs-service` 必须使用 **高德 Web 服务 Key**

### 14.4 AI 问诊请求超时

请检查：

- 大模型 API Key 是否正确
- 模型服务网络是否正常
- 前端请求超时时间是否过短（建议适当调大）

---

## 15. 后续可扩展方向

- 宠物就诊预约
- 宠物健康日历
- 多模型 AI 问诊切换
- 图片上传辅助问诊
- 更细粒度的个人中心可视化大屏
- 通知推送（短信 / 邮件 / WebSocket）
- Docker 容器化部署

---

## 16. 项目说明

本项目主要用于课程设计 / 软件竞赛 / 微服务综合实践场景，重点体现：

- 微服务拆分
- 前后端分离
- 健康数据管理
- AI 能力接入
- LBS 地图服务接入
- 数据可视化展示

---
