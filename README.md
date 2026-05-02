# 医院挂号预约系统

> 本科毕业设计项目 - 医院挂号预约系统

## 项目概述

医院挂号预约系统是一个基于 B/S 架构的医疗服务管理系统，采用前后端分离模式，支持患者、医生、管理员三端操作。系统实现了在线预约挂号、排班管理、病历管理、数据统计等核心功能。

## 技术栈

### 后端技术
- **框架**: Spring 5.0 + SpringMVC + MyBatis-Plus
- **语言**: Java 8
- **数据库**: MySQL 5.7+
- **构建工具**: Maven
- **工具库**: Hutool、FastJSON、Druid连接池

### 前端技术
- **框架**: Vue 2.6.x
- **UI组件**: Element UI
- **图表库**: ECharts
- **路由**: Vue Router
- **HTTP客户端**: Axios

## 功能模块

### 患者端功能
- [x] 用户注册 / 登录 / 修改密码
- [x] 查看科室列表
- [x] 查看医生信息（职称、专长）
- [x] 查看医生排班及剩余号源
- [x] 在线预约挂号（选科室→选医生→选日期→选时段）
- [x] 查看我的预约、取消预约（就诊前可取消）
- [x] 个人信息管理

### 医生端功能
- [x] 用户登录 / 个人中心
- [x] 查看本人排班
- [x] 查看当日预约患者列表
- [x] 接诊确认（标记已就诊）
- [x] 病历录入（症状、诊断、医嘱）
- [x] 查看历史就诊记录

### 管理员端功能
- [x] 用户管理（患者、医生账号增删改查）
- [x] 科室管理
- [x] 医生管理（分配科室、设置职称）
- [x] 排班管理（设置日期、时段、号源数）
- [x] 预约管理（查看所有预约、手动取消、导出）
- [x] 数据统计（预约量、就诊率图表）

## 数据库设计

### 数据表结构

| 表名 | 说明 |
|------|------|
| `user` | 患者表 |
| `doctor` | 医生表 |
| `department` | 科室表 |
| `schedule` | 排班表 |
| `appointment` | 预约表 |
| `medical_record` | 病历表 |
| `admin` | 管理员表 |

### ER图关系

```
user 1:N appointment N:1 doctor
doctor N:1 department
doctor 1:N schedule
schedule 1:N appointment
appointment 1:1 medical_record
```

## 项目结构

```
医院挂号预约系统/
├── backend/                    # 后端项目
│   ├── src/main/java/com/example/hospital/
│   │   ├── controller/        # REST API 控制层
│   │   ├── service/           # 业务逻辑层
│   │   ├── mapper/            # 数据访问层
│   │   ├── entity/            # 实体类
│   │   ├── dto/               # 数据传输对象
│   │   ├── config/            # 配置类
│   │   └── exception/         # 异常处理
│   ├── src/main/resources/
│   │   ├── mapper/            # MyBatis 映射文件
│   │   ├── applicationContext.xml
│   │   ├── springmvc.xml
│   │   ├── mybatis-config.xml
│   │   └── db.properties
│   └── pom.xml
├── frontend/                   # 前端项目
│   ├── src/
│   │   ├── views/             # 页面视图
│   │   │   ├── patient/       # 患者端页面
│   │   │   ├── doctor/        # 医生端页面
│   │   │   └── admin/         # 管理员端页面
│   │   ├── api/               # API 请求封装
│   │   ├── router/            # 路由配置
│   │   ├── App.vue
│   │   └── main.js
│   ├── package.json
│   └── vue.config.js
├── hospital.sql               # 数据库初始化脚本
└── README.md                  # 项目说明文档
```

## 部署说明

### 环境要求

| 软件 | 版本要求 |
|------|----------|
| JDK | 1.8+ |
| MySQL | 5.7+ |
| Maven | 3.6+ |
| Node.js | 14+ |

### 步骤一：数据库配置

1. 创建数据库：

```sql
CREATE DATABASE hospital DEFAULT CHARACTER SET utf8mb4;
```

2. 执行初始化脚本：

```bash
mysql -u root -p hospital < hospital.sql
```

### 步骤二：后端部署

1. 进入后端目录：

```bash
cd backend
```

2. 修改数据库配置（`src/main/resources/db.properties`）：

```properties
jdbc.url=jdbc:mysql://localhost:3306/hospital?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai
jdbc.username=root
jdbc.password=your_password
```

3. 使用 Maven 打包：

```bash
mvn clean package
```

4. 部署到 Tomcat：
   - 将 `target/hospital.war` 复制到 Tomcat 的 `webapps` 目录
   - 启动 Tomcat

### 步骤三：前端部署

1. 进入前端目录：

```bash
cd frontend
```

2. 安装依赖：

```bash
npm install
```

3. 启动开发服务器：

```bash
npm run dev
```

4. 构建生产版本：

```bash
npm run build
```

### 访问地址

| 服务 | 地址 |
|------|------|
| 前端 | http://localhost:8081 |
| 后端API | http://localhost:8080/api |

## 默认账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | 123456 |
| 医生 | doctor1 | 123456 |
| 医生 | doctor2 | 123456 |
| 患者 | testuser | 123456 |

## 测试用例

| 功能模块 | 测试项 | 预期结果 |
|----------|--------|----------|
| 用户注册 | 输入有效信息 | 注册成功 |
| 用户登录 | 输入正确账号密码 | 登录成功并跳转 |
| 预约挂号 | 选择科室→医生→日期→时段 | 预约成功，号源减少 |
| 取消预约 | 在预约列表点击取消 | 预约取消，号源恢复 |
| 接诊确认 | 医生点击接诊按钮 | 状态变为已就诊 |
| 病历录入 | 填写症状、诊断、医嘱 | 病历保存成功 |
| 数据统计 | 访问统计页面 | 显示图表数据 |

## 开发说明

### 代码规范

1. **命名规范**：
   - 类名使用 PascalCase
   - 方法名和变量名使用 camelCase
   - 常量名使用 UPPER_CASE

2. **注释规范**：
   - 类、方法必须有 Javadoc 注释
   - 复杂逻辑需要添加注释说明

3. **异常处理**：
   - 使用全局异常处理器统一处理异常
   - 避免在 Controller 层捕获异常

### 开发流程

1. 先设计数据库表结构
2. 创建实体类和 Mapper
3. 实现 Service 层业务逻辑
4. 编写 Controller 层 REST API
5. 开发前端页面组件

## 技术亮点

1. **前后端分离**：采用 RESTful API 架构，前端通过 Axios 调用后端接口
2. **响应式设计**：使用 Vue + Element UI 实现响应式界面
3. **数据可视化**：使用 ECharts 实现数据统计图表
4. **跨域处理**：配置 CORS 过滤器支持跨域请求
5. **异常处理**：全局异常处理器统一处理异常

## 项目特点

- ✅ 零代码外漏，代码结构清晰
- ✅ 图表齐全，支持数据可视化
- ✅ 防查重设计，代码风格统一
- ✅ 完全对齐计算机本科毕设标准

## License

MIT License

## 联系方式

如有问题，请联系项目开发者。