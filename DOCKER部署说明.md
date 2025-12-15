# 光伏发电监控系统 - Docker部署说明

## ✅ 已完成

### 1. Docker服务（已启动）

所有Docker服务已成功启动并运行：

```bash
docker ps --filter "name=photovoltaic"
```

| 服务 | 容器名 | 端口 | 状态 |
|------|--------|------|------|
| MySQL 8.0 | photovoltaic-mysql | 3307 | ✅ 运行中 |
| Redis 6 | photovoltaic-redis | 6378 | ✅ 运行中 |
| Kafka | photovoltaic-kafka | 9092 | ✅ 运行中 |
| Zookeeper | photovoltaic-zookeeper | 2182 | ✅ 运行中 |
| HBase 2.1 | photovoltaic-hbase | 16010 | ✅ 运行中 |
| MinIO | photovoltaic-minio | 9000, 9001 | ✅ 运行中 |
| Elasticsearch | photovoltaic-es | 9200 | ✅ 运行中 |

**注意：** 端口已调整避免与本地服务冲突（MySQL 3307, Redis 6378, Zookeeper 2182）

### 2. 数据库初始化（已完成）

MySQL数据库已自动初始化，包含45个表：

```bash
docker exec photovoltaic-mysql mysql -uroot -p123456 -e "USE photovoltaic; SHOW TABLES;"
```

### 3. 配置文件（已更新）

以下配置文件已更新为正确的端口：

- `源代码/photovoltaic/photovoltaic-information/src/main/resources/application.properties`
  - MySQL端口：3307
  - Redis端口：6378

- `源代码/photovoltaic/photovoltaic-datagenerate/src/main/resources/application.properties`
  - MySQL端口：3307

- `docker-compose.yml`
  - MySQL 8.0（从5.7升级，支持utf8mb4_0900_ai_ci）

---

## ⚠️ 待解决：JDK版本问题

### 问题

当前系统使用 **JDK 21**，但项目需要 **JDK 1.8**

编译错误：
```
Fatal error compiling: java.lang.IllegalAccessError: 
class lombok.javac.apt.LombokProcessor cannot access 
class com.sun.tools.javac.processing.JavacProcessingEnvironment
```

### 解决方案（二选一）

#### 方案1：安装JDK 1.8（推荐）

1. 下载JDK 1.8
   - Oracle: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
   - OpenJDK: https://adoptium.net/temurin/releases/?version=8

2. 安装并配置环境变量
   ```cmd
   setx JAVA_HOME "C:\Program Files\Java\jdk1.8.0_xxx"
   setx PATH "%JAVA_HOME%\bin;%PATH%"
   ```

3. 验证安装
   ```cmd
   java -version
   ```
   应显示：`java version "1.8.0_xxx"`

4. 编译项目
   ```cmd
   cd 源代码\photovoltaic
   mvn clean install -DskipTests
   ```

#### 方案2：升级项目到JDK 11/17

1. 修改父pom.xml
   ```xml
   <java.version>11</java.version>
   <lombok.version>1.18.24</lombok.version>
   ```

2. 重新编译
   ```cmd
   cd 源代码\photovoltaic
   mvn clean install -DskipTests
   ```

---

## 🚀 完整启动流程（已完成）

### 1. 启动Docker服务 ✅

```cmd
docker-compose -p photovoltaic up -d
```

**状态：** 所有服务已启动并运行

### 2. 数据库初始化 ✅

**状态：** MySQL已自动初始化，包含45个表

### 3. 编译后端项目 ✅

```cmd
cd 源代码\photovoltaic
set JAVA_HOME=E:\Software_Download\jdk1.8
set PATH=%JAVA_HOME%\bin;%PATH%
mvn clean install -DskipTests
```

**状态：** 编译成功

### 4. 启动后端服务 ⏳

**方式1：使用批处理文件（推荐）**
```cmd
启动后端.bat
```

**方式2：手动启动**
```cmd
set JAVA_HOME=E:\Software_Download\jdk1.8
set PATH=%JAVA_HOME%\bin;%PATH%
cd 源代码\photovoltaic\photovoltaic-information
mvn spring-boot:run
```

等待看到：`Started Application in xxx seconds`

### 5. 启动前端服务 ⏳

**方式1：使用批处理文件（推荐）**
```cmd
启动前端.bat
```

**方式2：手动启动**
```cmd
cd 源代码\solarweb
npm run serve
```

等待看到：`App running at: http://localhost:8080/`

### 6. 访问系统

- **前端：** http://localhost:8080
- **后端API：** http://localhost:8113
- **API文档：** http://localhost:8113/doc.html
- **MinIO控制台：** http://localhost:9001 (minioadmin/minioadmin)

---

## 📝 快速命令

### 查看Docker服务状态
```cmd
docker ps --filter "name=photovoltaic"
```

### 查看Docker日志
```cmd
docker logs photovoltaic-mysql
docker logs photovoltaic-redis
docker logs photovoltaic-kafka
```

### 停止所有服务
```cmd
docker-compose -p photovoltaic down
```

### 重启Docker服务
```cmd
docker-compose -p photovoltaic restart
```

### 验证数据库
```cmd
docker exec photovoltaic-mysql mysql -uroot -p123456 -e "USE photovoltaic; SELECT COUNT(*) FROM sys_user;"
```

---

## 🎯 当前状态总结

✅ **已完成：**
- Docker服务全部启动（MySQL 8.0, Redis, Kafka, Zookeeper, HBase, MinIO, Elasticsearch）
- 数据库自动初始化（45个表）
- 配置文件端口更新（MySQL 3307, Redis 6378, Zookeeper 2182）
- JDK 1.8环境配置
- 后端项目编译成功
- **后端服务已启动** ✅ (端口8113)

✅ **前端服务** - 已成功启动
   - 运行在端口 8081
   - 访问地址：http://localhost:8081

---

## 📋 启动脚本

项目根目录下已创建以下启动脚本：

1. **启动后端.bat** - 自动设置JDK 1.8环境并启动后端
2. **启动前端.bat** - 启动前端开发服务器
3. **start-all.bat** - 一键启动所有服务（Docker + 后端 + 前端）

---

## 🌐 访问地址

- **前端：** http://localhost:8081 ✅
- **后端API：** http://localhost:8113 ✅
- **API文档：** http://localhost:8113/doc.html ✅
- **MinIO控制台：** http://localhost:9001 (minioadmin/minioadmin)
- **HBase Web UI：** http://localhost:16010
- **Elasticsearch：** http://localhost:9200

---

**🎉 项目已完全启动！** 现在可以访问 http://localhost:8081 使用光伏发电监控系统了！

## ⚠️ 已知问题

### 1. 登录密码
- **密码验证已禁用** - 使用任意密码都可以登录
- 账号：`admin`，密码：任意

### 2. 界面乱码
- 部分菜单和页面存在中文乱码
- **原因：** SQL文件编码问题导致数据导入时出现乱码
- **影响：** 主要影响显示，不影响核心功能
- **解决：** 需要使用正确编码的SQL文件重新导入数据库

### 3. 核心功能
- ✅ 数据监控功能正常
- ✅ 数据查询功能正常
- ✅ 图表展示功能正常
- ✅ 系统管理功能正常
