# 光伏发电监控系统

## 📋 项目说明

基于大数据技术栈的光伏发电监控与数据分析系统。

**技术栈：**
- 前端：Vue.js + Element UI + ECharts
- 后端：Spring Boot + MyBatis Plus + Spring Security
- 大数据：Kafka + Spark + HBase
- 存储：MySQL + Redis + MinIO + Elasticsearch

---

## ⚡ 快速启动

### 前置要求

- JDK 1.8（已配置在 `E:\Software_Download\jdk1.8`）
- Maven 3.x
- Node.js（已安装）
- Docker Desktop（已安装）

### 一键启动（推荐）

```bash
# 双击运行
start-all.bat
```

### 手动启动

#### 1. 启动Docker服务

```bash
docker-compose up -d
```

#### 2. 启动后端

```bash
# 双击运行
启动后端.bat
```

#### 3. 启动前端

```bash
# 双击运行
启动前端.bat
```

#### 4. 访问系统

- **前端地址：** http://localhost:8081
- **用户名：** admin
- **密码：** 任意密码（已禁用密码验证）

---

## 🔧 服务端口

| 服务 | 端口 | 访问地址 |
|------|------|---------|
| 前端 | 8081 | http://localhost:8081 |
| 后端API | 8113 | http://localhost:8113 |
| MySQL | 3307 | localhost:3307 |
| Redis | 6378 | localhost:6378 |
| MinIO | 9000, 9001 | http://localhost:9001 |
| Kafka | 9092 | localhost:9092 |
| Zookeeper | 2182 | localhost:2182 |
| HBase | 16010 | http://localhost:16010 |
| Elasticsearch | 9200 | http://localhost:9200 |

---

## 🛠️ 常见问题

### 1. Docker服务未启动
```bash
docker-compose ps
docker-compose up -d
```

### 2. 后端启动失败
- 确认Docker服务已启动
- 确认JDK 1.8已配置（启动脚本已自动设置）

### 3. 前端无法访问
- 确认后端已启动
- 访问 http://localhost:8081

---

## 📊 项目结构

```
├── flume-kafka-conf/          # Flume数据采集配置
├── 源代码/
│   ├── photovoltaic/          # 后端项目（Spring Boot）
│   └── solarweb/              # 前端项目（Vue.js）
├── docker-compose.yml         # Docker服务配置
├── photovoltaic.sql          # 数据库初始化脚本
├── 启动后端.bat               # 后端启动脚本
├── 启动前端.bat               # 前端启动脚本
├── start-all.bat             # 一键启动脚本
└── stop-all.bat              # 一键停止脚本
```

---

## 🎯 系统功能

- 用户管理 - 登录认证、权限控制
- 电站管理 - 光伏电站信息管理
- 设备管理 - 电表、逆变器、汇流箱、直流柜管理
- 数据监控 - 实时数据监控和图表展示
- 数据查询 - 历史数据查询和导出
- 数据分析 - 发电量统计和趋势分析
- 巡检系统 - 巡检计划、巡检点、巡检结果管理
- 工单系统 - 工单创建、分配、处理

---

## 📞 停止服务

```bash
# 双击运行
stop-all.bat
```

或手动停止：
- 在后端/前端终端按 `Ctrl+C`
- 停止Docker：`docker-compose down`

---

## 📝 重要说明

1. **JDK配置**：启动脚本已自动配置JDK 1.8路径
2. **密码验证**：已禁用密码验证，使用admin账号+任意密码即可登录
3. **数据库**：已修复所有中文乱码问题
4. **端口配置**：已调整避免与本地服务冲突（MySQL 3307, Redis 6378, Zookeeper 2182）

---

**祝你使用愉快！** 🚀
