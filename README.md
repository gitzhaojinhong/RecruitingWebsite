# 智能AI招聘与简历全生命周期管理系统

## 项目简介

本项目是一款基于前后端分离架构的智能招聘管理平台，面向应聘者和HR两类用户，覆盖从职位发布、简历投递、面试安排到录用决策的完整招聘生命周期。系统集成阿里云通义千问大模型，提供AI求职辅导、职能匹配度分析与结构化面试题生成等智能化服务。

## 技术栈

### 后端
| 技术 | 版本 |
|:---|:---|
| Spring Boot | 3.5.14 |
| Java | 21 |
| MyBatis | 3.0.5 |
| MySQL | 8.0 |
| LangChain4j | 1.1.0-beta7 |
| Hutool | 5.8.44 |
| PageHelper | 1.4.7 |
| Knife4j | 4.5.0 |
| Maven | 3.9+ |

### 前端
| 技术 | 版本 |
|:---|:---|
| Vue | 3.5.32 |
| Vite | 8.0.10 |
| TypeScript | 6.0.2 |
| Vue Router | 5.0.6 |
| Pinia | 3.0.4 |
| Axios | 1.15.2 |
| Marked | 18.0.3 |

### AI
- 阿里云通义千问（qwen-max）
- SSE 流式响应

## 功能特性

### 应聘者端
- 用户注册与登录（JWT 认证）
- 职位搜索与筛选（关键词、地点、经验、学历、薪资范围）
- 个人简历的创建、编辑与删除（JSON 格式存储）
- 岗位投递与投递记录查看
- 面试通知查看与确认
- AI 智能助手（求职辅导对话、职能匹配度分析、面试题自动生成）

### HR端
- 企业信息管理
- 岗位发布、编辑与删除
- 投递简历筛选与状态流转
- 面试安排（时间、地点、联系人）与结果录入
- 招聘数据统计

## 项目结构

```
RecruitingWebsite/
├── src/main/java/com/recruitingwebsite/    # 后端源码
│   ├── controller/                         # REST API 控制器
│   ├── service/                            # 业务逻辑层
│   ├── mapper/                             # 数据访问层
│   ├── domain/                             # 实体/视图/传输对象
│   ├── enums/                              # 枚举常量
│   ├── exception/                          # 异常处理
│   ├── utils/                              # 工具类
│   ├── config/                             # 配置类
│   ├── filter/                             # 过滤器
│   ├── interceptor/                        # 拦截器
│   └── ailangchain/                        # AI 模块
├── src/main/resources/
│   ├── mapper/                             # MyBatis XML 映射文件
│   ├── application.yaml                    # 应用配置
│   └── system-prompt.txt                   # AI 系统提示词
├── RecruitingWebsiteVue/                   # 前端源码
│   ├── src/
│   │   ├── views/                          # 页面组件
│   │   ├── api/                            # 接口封装
│   │   ├── router/                         # 路由配置
│   │   ├── stores/                         # Pinia 状态管理
│   │   └── utils/                          # 工具函数
│   └── package.json
├── pom.xml                                 # Maven 构建配置
├── mvnw / mvnw.cmd                         # Maven Wrapper 脚本
└── .mvn/wrapper/                           # Maven Wrapper 配置
```

## 快速开始

### 环境要求
- JDK 21
- Node.js 18+
- MySQL 8.0

### 数据库初始化
1. 创建数据库 `recruiting_website`（字符集 utf8mb4）
2. 执行数据库初始化 SQL（如提供）或根据实体类自动建表
3. 修改 `src/main/resources/application.yaml` 中的数据库连接配置：
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/recruiting_website?useUnicode=true&characterEncoding=utf-8
       username: your_username
       password: your_password
   ```

### 后端启动
```bash
# 进入项目根目录
./mvnw spring-boot:run
# Windows 使用: mvnw.cmd spring-boot:run
```
后端服务默认运行在 `http://localhost:8080`

### 前端启动
```bash
# 进入前端目录
cd RecruitingWebsiteVue

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```
前端服务默认运行在 `http://localhost:5173`

### AI 配置

项目通过 `spring.config.import` 引入外部配置文件 `api_key.yaml` 管理敏感密钥。请在 `src/main/resources/` 下创建 `api_key.yaml`，内容如下：

```yaml
dashscopeAI:
  api-key: your_dashscope_api_key

bigmodelAI:
  api-key: your_bigmodel_api_key
```

- **DashScope API Key**：用于 LangChain4j 接入通义千问大模型（chat / streaming / embedding），获取地址：https://bailian.console.aliyun.com/
- **BigModel API Key**：用于 BigModel 相关服务，获取地址：https://open.bigmodel.cn/

`application.yaml` 中已通过 `${dashscopeAI.api-key}` 和 `${bigmodelAI.api-key}` 引用上述配置，无需直接修改主配置文件。

## 接口文档

项目集成 Knife4j（Swagger），启动后端后访问：

```
http://localhost:8080/doc.html
```

## 数据库设计

系统包含 9 张核心数据表：

| 表名 | 说明 |
|:---|:---|
| user | 用户表（应聘者 / HR 双角色） |
| company | 企业表 |
| job | 岗位表 |
| resume | 简历表（content 字段为 JSON 格式） |
| application | 投递记录表 |
| interview | 面试表 |
| job_tag | 岗位标签表 |
| company_tag | 企业标签表 |
| recruitment_stat | 招聘统计表 |

## 团队信息

软件工程综合课程设计项目
