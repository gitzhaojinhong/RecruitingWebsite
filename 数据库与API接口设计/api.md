# 1.求职者api

## 1.1 职位页面相关

### 1.1.1 职位搜索列表

**GET** `/api/job/search`

**查询参数**:

| 参数       | 类型    | 必填 | 说明                                       |
| ---------- | ------- | ---- | ------------------------------------------ |
| pageNum    | Int     | 否   | 页码，默认1                                |
| pageSize   | Int     | 否   | 每页条数，默认10                           |
| keyword    | String  | 否   | 搜索关键词（职位名称）                     |
| location   | String  | 否   | 工作地点                                   |
| experience | String  | 否   | 经验要求                                   |
| education  | String  | 否   | 学历要求                                   |
| salaryMin  | Decimal | 否   | 最低薪资                                   |
| salaryMax  | Decimal | 否   | 最高薪资                                   |
| tag        | Long    | 否   | 职位类型（技术开发/产品设计等）关联job_tag |
| companyId  | Long    | 否   | 按公司筛选                                 |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 128,
    "pages": 13,
    "list": [
      {
        "id": 100,
        "title": "高级Java开发工程师",
        "salaryMin": 25000,
        "salaryMax": 40000,
        "location": "深圳·南山区科技园",
        "experience": "3-5年",
        "education": "本科及以上",
        "headcount": 3,
        "description": "岗位职责简述...",
        "tags": ["3-5年经验", "本科及以上", "全职", "招3人"],
        "company": {
          "id": 1,
          "name": "腾讯科技有限公司",
          "logo": "https://example.com/tencent-logo.png",
          "size": "10000人以上"
        },
        "updatedAt": "2024-01-18 10:00:00",
      },
  }
}
```

---

### 1.1.2 查询简历

**GET** `/api/resume/my-list`

userId后端通过UserContext.getUserId()获取

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": [
    {
      "id": 50,
      "title": "Java开发工程师 - 主简历",
      "content": "{...}",
      "createdAt": "2024-01-15 10:00:00",
      "updatedAt": "2024-01-20 15:30:00"
    },
    {
      "id": 51,
      "title": "全栈开发工程师 - 备选简历",
      "content": "{...}",
      "createdAt": "2024-01-10 09:00:00",
      "updatedAt": "2024-01-10 09:00:00"
    }
  ]
}
```

---

### 

### 1.1.3 立即投递

**POST** `/api/application`

userId后端通过UserContext.getUserId()获取

**请求参数**:

```json
{
  "jobId": 100,
  "resumeId": 50
}
```

| 字段     | 类型 | 必填 | 说明   |
| -------- | ---- | ---- | ------ |
| jobId    | Long | 是   | 岗位ID |
| resumeId | Long | 是   | 简历ID |

**响应示例**:

```json
{
  "code": 200,
  "msg": "投递成功",
  "data": {}
}
```

---

## 1.2 公司页面相关

### 1.2.1 公司搜索列表（求职者视角）

**GET** `/api/company/search`

**查询参数**:

| 参数     | 类型   | 必填 | 说明                      |
| -------- | ------ | ---- | ------------------------- |
| pageNum  | Int    | 否   | 页码，默认1               |
| pageSize | Int    | 否   | 每页条数，默认10          |
| keyword  | String | 否   | 公司名称搜索              |
| tag      | Long   | 否   | 标签类型(关联company_tag) |
| size     | String | 否   | 企业规模                  |
| location | String | 否   | 所在城市                  |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 86,
    "pages": 9,
    "list": [
      {
        "id": 1,
        "name": "腾讯科技有限公司",
        "logo": "https://example.com/tencent-logo.png",
        "companyTag": "互联网/IT",
        "size": "100000+人",
        "address": "深圳市南山区科技园",
        "createdAt": "1998-11-11"
      }
    ]
  }
}
```

---

### 1.2.2 查询详情（公司全部详情+职位列表）

职位搜索方法调用1.1.1中的searchJobs方法



公司详情查询

**GET** `/api/company/{companyId}`

**路径参数**: companyId - 公司ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "name": "腾讯科技有限公司",
    "logo": "https://example.com/tencent-logo.png",
    "companyTag": "互联网/IT",
    "size": "100000+人",
    "address": "深圳市南山区科技园南路1号腾讯大厦",
    "description": "腾讯科技有限公司成立于1998年，是中国领先的互联网科技公司...",
  }
}
```

---

## 1.3 个人中心

### 1.3.1 查看个人信息

**GET** `/api/user/info`

userId后端通过UserContext.getUserId()获取

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 1,
    "role": 1,
    "username": "zhangsan",
    "password": "123",
    "name": "张三",
    "phone": "13800138000",
    "email": "zhangsan@example.com",
    "avatar": "https://example.com/avatar.jpg"
  }
}
```

---

### 1.3.2 修改个人信息

**PUT** `/api/user/info`

userId后端通过UserContext.getUserId()获取

**请求参数**:

```json
{
    "username": "zhangsan",
    "password": "123",
    "name": "张三",
    "phone": "13800138000",
    "email": "zhangsan@example.com",
    "avatar": "https://example.com/avatar.jpg"
}
```

**响应示例**:

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": null
}
```

---

### 1.3.3 创建简历

**POST** `/api/resume`

**请求参数**:

```json
{
  "title": "Java开发工程师 - 主简历",
  "content": "{...}" // JSON字符串或对象toString格式
}
```

**响应示例**:

```json
{
  "code": 200,
  "msg": "创建成功",
  "data": null
}
```

---

### 

### 1.3.4 修改简历

**PUT** `/api/resume/{resumeId}`

**路径参数**: resumeId - 简历ID

**请求参数**:

```json
{
  "title": "Java高级开发工程师 - 更新版",
  "content": "{...}"
}
```

**响应示例**:

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": null
}
```

---

### 

### 1.3.5 删除简历

**DELETE** `/api/resume/{resumeId}`

**路径参数**: resumeId - 简历ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "删除成功",
  "data": null
}
```

---

### 1.3.6 查询简历

前端通过向父组件索要



### 1.3.7 投递记录列表

**GET** `/api/application/my-list`

**查询参数**:

| 参数     | 类型 | 必填 | 说明                                                       |
| -------- | ---- | ---- | ---------------------------------------------------------- |
| pageNum  | Int  | 否   | 页码，默认1                                                |
| pageSize | Int  | 否   | 每页条数，默认10                                           |
| status   | Int  | 否   | 状态筛选：1-待处理，2-已查看，3-面试中，4-已录用，5-已拒绝 |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 25,
    "pages": 3,
    "list": [
      {
        "id": 200,
        "job": {
          "id": 100,
          "title": "高级Java开发工程师",
          "salaryMin": 25000,
          "salaryMax": 40000,
          "location": "深圳·南山区"
        },
        "company": {
          "id": 1,
          "name": "腾讯科技有限公司"
        },
        "resumeId": 50,
        "status": 3,
        "statusText": "面试中",
        "createdAt": "2024-01-20 10:00:00",
        "updatedAt": "2024-01-25 16:30:00"
      },
    ]
  }
}
```

---

### 

### 1.3.8 面试通知列表

**GET** `/api/interview/my-list`

**查询参数**:

| 参数     | 类型 | 必填 | 说明                                          |
| -------- | ---- | ---- | --------------------------------------------- |
| pageNum  | Int  | 否   | 页码，默认1                                   |
| pageSize | Int  | 否   | 每页条数，默认10                              |
| status   | Int  | 否   | 状态筛选：null-待参加，1-通过，2-二面，3-淘汰 |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 8,
    "pages": 1,
    "list": [
      {
        "id": 300,
        "job": {
          "id": 100,
          "title": "高级Java开发工程师 - 二面"
        },
        "company": {
          "id": 1,
          "name": "腾讯科技有限公司"
        },
        "interviewTime": "2024-01-28 14:00:00",
        "interviewLocation": "深圳市南山区科技园腾讯大厦A座15层会议室B",
        "contactPerson": "李经理",
        "contactPhone": "0755-86013388",
        "comment": "",
        "status": "待参加",
        "createdAt": "2024-01-25 10:00:00"
      },
    ]
  }
}
```

---

### 



### 1.3.9 确认参加面试(修改面试表状态)

**PUT** `/api/interview/{interviewId}/status`

**路径参数**: interviewId - 面试ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "确认成功",
  "data": null
}
```

# 2. 登录注册

## 2.1 用户登录

**POST** `/api/user/login`

**请求参数**:

```json
{
  "username": "zhangsan",
  "password": "123456",
  "role":1//区分应聘者登录和HR登录
}
```

**响应示例**:

```json
{
  "code": 200,
  "msg": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }
}
```

---

## 2.2 用户注册

**POST** `/api/user/register`

**请求参数**:

```json
{
  "username": "zhangsan",
  "password": "123456",
  "role": 1//区分应聘者登录和HR注册
}
```

| 字段     | 类型   | 必填 | 说明                 |
| -------- | ------ | ---- | -------------------- |
| username | String | 是   | 用户名（唯一）       |
| password | String | 是   | 密码                 |
| role     | Int    | 是   | 角色：1-求职者，2-HR |

**响应示例**:

```json
{
  "code": 200,
  "msg": "注册成功",
  "data": null
}
```

---







# 3.企业HR api

## 3.1岗位页面相关

**企业id后端通过登录用户（UserContext.getUserId()）关联企业表获取**

### 3.1.1 发布新岗位

**POST** `/api/job`

**请求参数**:

```json
{
  "tagId": 1001,
  "title": "Java高级开发工程师",
  "salaryMin": 25000.00,
  "salaryMax": 40000.00,
  "location": "北京市朝阳区",
  "experience": "3-5年",
  "education": "本科",
  "headcount": 3,
  "description": "负责公司核心业务系统的架构设计",
  "requirements": "精通Java编程语言"
}
```

**响应示例**:

```json
{
  "code": 200,
  "msg": "发布成功",
  "data": null
}
```

---

### 3.1.2 修改岗位信息

**PUT** `/api/job/{jobId}`

**路径参数**: jobId - 岗位ID

**请求参数**:

```json
{
  "tagId": 1001,
  "title": "Java高级开发工程师",
  "salaryMin": 25000.00,
  "salaryMax": 40000.00,
  "location": "北京市朝阳区",
  "experience": "3-5年",
  "education": "本科",
  "headcount": 3,
  "description": "负责公司核心业务系统的架构设计",
  "requirements": "精通Java编程语言"
}
```

**响应示例**:

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": null
}
```

---

### 3.1.3 删除岗位

**DELETE** `/api/job/{jobId}`

**路径参数**: jobId - 岗位ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "删除成功",
  "data": null
}
```

---

### 3.1.5 获取岗位详情

**GET** `/api/job/{jobId}`

**路径参数**: jobId - 岗位ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
      "tagId": 1001,
      "title": "Java高级开发工程师",
      "salaryMin": 25000.00,
      "salaryMax": 40000.00,
      "location": "北京市朝阳区",
      "experience": "3-5年",
      "education": "本科",
      "headcount": 3,
      "description": "负责公司核心业务系统的架构设计",
      "requirements": "精通Java编程语言",
      "createdAt":"创建时间"，
      "updatedAt":"更新时间"
    }
}
```

---

### 3.1.6 企业岗位列表（带统计）

**GET** `/api/job/list`

**查询参数**:

| 参数     | 类型   | 必填 | 说明                               |
| -------- | ------ | ---- | ---------------------------------- |
| pageNum  | Int    | 否   | 页码，默认1                        |
| pageSize | Int    | 否   | 每页条数，默认10                   |
| keyword  | String | 否   | 搜索关键词（岗位名称）             |
| tag      | int    | 否   | 岗位标签（下拉框，查询岗位标签表） |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 24,
    "pages": 3,
    "list": [
          {
          "tag": "标签", //关联标签表
          "title": "Java高级开发工程师",
          "salaryMin": 25000.00,
          "salaryMax": 40000.00,
          "location": "北京市朝阳区",
          "experience": "3-5年",
          "education": "本科",
          "headcount": 3,
          "description": "负责公司核心业务系统的架构设计",
          "requirements": "精通Java编程语言",
          "createdAt":"创建时间"，
          "updatedAt":"更新时间"
        },
          {
          "tag": "标签", //关联标签表
          "title": "Java高级开发工程师",
          "salaryMin": 25000.00,
          "salaryMax": 40000.00,
          "location": "北京市朝阳区",
          "experience": "3-5年",
          "education": "本科",
          "headcount": 3,
          "description": "负责公司核心业务系统的架构设计",
          "requirements": "精通Java编程语言",
          "createdAt":"创建时间"，
          "updatedAt":"更新时间"
        }
    ]
  }
}
```

---

### 3.1.7 获取岗位标签列表

**GET** `/api/job-tags/list`

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
      "id":111,
      "tagName":"标签一"
    }
}
```

---

## 3.2 应聘者简历管理

**企业id后端通过登录用户（UserContext.getUserId()）关联企业表获取**

### 3.2.1 条件查询投递记录（简历收件箱）

**GET** `/api/hr/applications`

**查询参数**:

| 参数     | 类型   | 必填 | 说明                                                         |
| -------- | ------ | ---- | ------------------------------------------------------------ |
| pageNum  | Int    | 否   | 页码，默认1                                                  |
| pageSize | Int    | 否   | 每页条数，默认10                                             |
| keyword  | String | 否   | 搜索关键词（岗位名称或求职者姓名）                           |
| tag      | Long   | 否   | 岗位标签筛选（关联job_tag表）                                |
| status   | Int    | 否   | 状态筛选：1-待处理，2-已查看                                 |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 15,
    "pages": 2,
    "list": [
      {
        "id": 201,
        "job": {
          "id": 100,
          "title": "Java高级开发工程师",
          "salaryMin": 25000,
          "salaryMax": 40000,
          "location": "北京市朝阳区"
        },
        "tag": "技术开发",
        "resumeId": 50,
        "seekerName": "张三",
        "status": 1,
        "statusText": "待处理",
        "createdAt": "2024-01-20 10:00:00",
        "updatedAt": "2024-01-20 10:00:00"
      },
      {
        "id": 205,
        "job": {
          "id": 101,
          "title": "前端开发工程师",
          "salaryMin": 18000,
          "salaryMax": 30000,
          "location": "北京市海淀区"
        },
        "tag": "技术开发",
        "resumeId": 55,
        "seekerName": "李四",
        "status": 2,
        "statusText": "已查看",
        "createdAt": "2024-01-19 14:30:00",
        "updatedAt": "2024-01-20 09:00:00"
      }
    ]
  }
}
```

---

### 3.2.2 查看投递记录详情（含完整简历）

**GET** `/api/hr/applications/{applicationId}`

**路径参数**: applicationId - 投递记录ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 201,
    "job": {
      "id": 100,
      "title": "Java高级开发工程师",
      "salaryMin": 25000,
      "salaryMax": 40000,
      "location": "北京市朝阳区",
      "experience": "3~5年",
      "education": "本科",
      "headcount": 3
    },
    "tag": "技术开发",
    "resume": {
      "id": 50,
      "title": "Java开发工程师 - 主简历",
      "content": "{\"name\":\"张三\",\"phone\":\"13800138000\",\"email\":\"zhangsan@example.com\",...}",
      "createdAt": "2024-01-15 10:00:00",
      "updatedAt": "2024-01-20 15:30:00"
    },
    "seekerName": "张三",
    "seekerPhone": "13800138000",
    "status": 1,
    "statusText": "待处理",
    "createdAt": "2024-01-20 10:00:00",
    "updatedAt": "2024-01-20 10:00:00"
  }
}
```

---

### 3.2.3 修改投递状态

**PUT** `/api/hr/applications/{applicationId}/status`

**路径参数**: applicationId - 投递记录ID

**请求参数**:

```json
{
  "status": 2
}
```

| 字段   | 类型 | 必填 | 说明                                                     |
| ------ | ---- | -------------------------------------------------------- |
| status | Int  | 是   | 目标状态：2-已查看，3-面试中                             |

> **业务规则**:
>
> - HR点击投递记录详情后 → `status` 改为 **2（已查看）**
> - HR在详情页点击「发起面试」按钮后 → 添加一条面试表数据

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

---









## 3.3 面试管理

**企业id后端通过登录用户（UserContext.getUserId()）关联企业表获取**

**面试表（interview）关联关系**: `interview.application_id` → `application`（投递记录）→ `job`（岗位）+ `resume`（简历）+ `user`（求职者）

### 3.3.1 条件查询面试记录列表

**GET** `/api/hr/interviews`

**查询参数**:

| 参数     | 类型   | 必填 | 说明                                                         |
| -------- | ------ | ---- | ------------------------------------------------------------ |
| pageNum  | Int    | 否   | 页码，默认1                                                  |
| pageSize | Int    | 否   | 每页条数，默认10                                             |
| keyword  | String | 否   | 搜索关键词（岗位名称或求职者姓名）                           |
| tag      | Long   | 否   | 岗位标签筛选（关联job_tag表）                                |
| status   | Int    | 否   | 面试状态筛选：0-待参加，1-确认参加，2-放弃参加，3-面试通过，4-面试淘汰 |

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "pageNum": 1,
    "pageSize": 10,
    "total": 8,
    "pages": 1,
    "list": [
      {
        "id": 301,
        "applicationId": 201,
        "job": {
          "id": 100,
          "title": "Java高级开发工程师",
          "salaryMin": 25000,
          "salaryMax": 40000,
          "location": "北京市朝阳区"
        },
        "tag": "技术开发",
        "seekerName": "张三",
        "seekerPhone": "13800138000",
        "interviewTime": "2024-01-28 14:00:00",
        "interviewLocation": "北京市朝阳区建国路88号SOHO现代城A座1201",
        "contactPerson": "李经理",
        "contactPhone": "0755-86013388",
        "status": 0,
        "statusText": "待参加",
        "createdAt": "2024-01-25 10:00:00",
        "updatedAt": "2024-01-25 10:00:00"
      },
      {
        "id": 302,
        "applicationId": 203,
        "job": {
          "id": 102,
          "title": "产品经理",
          "salaryMin": 20000,
          "salaryMax": 35000,
          "location": "北京市海淀区"
        },
        "tag": "产品设计",
        "seekerName": "王五",
        "seekerPhone": "13900139000",
        "interviewTime": "2024-01-27 10:30:00",
        "interviewLocation": "北京市海淀区中关村软件园二期B座8层",
        "contactPerson": "赵总监",
        "contactPhone": "010-88888888",
        "status": 3,
        "statusText": "面试通过",
        "comment": "技术能力扎实，沟通表达清晰，符合岗位要求",
        "createdAt": "2024-01-23 09:00:00",
        "updatedAt": "2024-01-27 16:00:00"
      }
    ]
  }
}
```

---

### 3.3.2 查看面试记录详情（含完整简历）

**GET** `/api/hr/interviews/{interviewId}`

**路径参数**: interviewId - 面试ID

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 301,
    "applicationId": 201,
    "job": {
      "id": 100,
      "title": "Java高级开发工程师",
      "salaryMin": 25000,
      "salaryMax": 40000,
      "location": "北京市朝阳区",
      "experience": "3~5年",
      "education": "本科",
      "headcount": 3
    },
    "tag": "技术开发",
    "seekerName": "张三",
    "seekerPhone": "13800138000",
    "seekerEmail": "zhangsan@example.com",
    "resume": {
      "id": 50,
      "title": "Java开发工程师 - 主简历",
      "content": "{\"name\":\"张三\",\"phone\":\"13800138000\",\"email\":\"zhangsan@example.com\",...}",
      "createdAt": "2024-01-15 10:00:00",
      "updatedAt": "2024-01-20 15:30:00"
    },
    "interviewTime": "2024-01-28 14:00:00",
    "interviewLocation": "北京市朝阳区建国路88号SOHO现代城A座1201",
    "contactPerson": "李经理",
    "contactPhone": "0755-86013388",
    "comment": "",
    "status": 0,
    "statusText": "待参加",
    "createdAt": "2024-01-25 10:00:00",
    "updatedAt": "2024-01-25 10:00:00"
  }
}
```

---

### 3.3.3 安排/创建面试（HR发起面试）

**POST** `/api/hr/interviews`

> **业务说明**: HR在投递记录详情页点击「发起面试」按钮时调用。创建面试记录的同时将对应投递记录的 status 改为 **3（面试中）**

**请求参数**:

```json
{
  "applicationId": 201,
  "interviewTime": "2024-02-05 10:00:00",
  "interviewLocation": "北京市朝阳区建国路88号SOHO现代城A座1201会议室",
  "contactPerson": "李经理",
  "contactPhone": "0755-86013388"
}
```

| 字段              | 类型     | 必填 | 说明                       |
| ----------------- | -------- | -------------------------- |
| applicationId     | Long     | 是   | 投递记录ID                 |
| interviewTime     | DateTime | 是   | 面试时间                   |
| interviewLocation | String   | 是   | 面试地点                   |
| contactPerson     | String   | 是   | 联系人（HR姓名或面试官姓名）|
| contactPhone      | String   | 是   | 联系电话                   |

**响应示例**:

```json
{
  "code": 200,
  "msg": "面试安排成功",
  "data": null
}
```

---

### 3.3.4 修改面试安排（时间/地点/联系人）

**PUT** `/api/hr/interviews/{interviewId}`

**路径参数**: interviewId - 面试ID

**请求参数**:

```json
{
  "interviewTime": "2024-02-06 14:00:00",
  "interviewLocation": "北京市朝阳区建国路88号SOHO现代城B座15层大会议室",
  "contactPerson": "王总监",
  "contactPhone": "010-66666666"
}
```

| 字段              | 类型     | 必填 | 说明           |
| ----------------- | -------- | -------------- |
| interviewTime     | DateTime | 是   | 面试时间       |
| interviewLocation | String   | 是   | 面试地点       |
| contactPerson     | String   | 是   | 联系人         |
| contactPhone      | String   | 是   | 联系电话       |

**响应示例**:

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": null
}
```

---

### 3.3.5 修改面试结果（录用/淘汰）

**PUT** `/api/hr/interviews/{interviewId}/result`

**路径参数**: interviewId - 面试ID

**请求参数**:

```json
{
  "status": 3,
  "comment": "技术能力扎实，沟通表达清晰，团队协作意识强，建议录用"
}
```

| 字段    | 类型   | 必填 | 说明                                                                                   |
| ------- | ------ | -------------------------------------------------------------------------------------- |
| status  | Int    | 是   | 面试结果：**3-面试通过（录用）**，**4-面试淘汰**                                       |
| comment | String | 否   | 面试评价                                                                               |

> **业务规则**:
>
> - 录用（status=3）：面试表 status 改为 **3**
> - 淘汰（status=4）：面试表 status 改为 **4** 

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": null
}
```

## 3.4 企业中心

**企业id后端通过登录用户（UserContext.getUserId()）关联企业表获取**

### 3.4.1 添加公司信息

**POST** `/api/company/mine`

> **说明**: 新创建的HR账号没有关联的企业信息，需要先创建。一个HR用户只能创建一家企业。

**请求参数**:

```json
{
  "tagId": 2001,
  "name": "某某科技有限公司",
  "size": "100~499人",
  "address": "北京市朝阳区建国路88号SOHO现代城A座1201",
  "description": "公司成立于2020年，专注于企业级软件开发与技术服务...",
  "logo": "https://example.com/logo.png"
}
```

| 字段        | 类型   | 必填 | 说明                       |
| ----------- | ------ | -------------------------- |
| tagId       | Long   | 是   | 企业标签ID（关联company_tag）|
| name        | String | 是   | 企业名称                   |
| size        | String | 是   | 企业规模                   |
| address     | String | 是   | 公司地址                   |
| description | String | 否   | 企业简介                   |
| logo        | String | 否   | 企业Logo URL               |

**响应示例**:

```json
{
  "code": 200,
  "msg": "创建成功",
  "data": null
}
```

---

### 3.4.2 查看公司信息

**GET** `/api/company/mine`

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 10,
    "tagId": 2001,
    "tagName": "互联网/IT",
    "name": "某某科技有限公司",
    "size": "100~499人",
    "address": "北京市朝阳区建国路88号SOHO现代城A座1201",
    "description": "公司成立于2020年，专注于企业级软件开发与技术服务...",
    "logo": "https://example.com/logo.png",
    "hrId": 5,
    "createdAt": "2024-01-01 10:00:00",
    "updatedAt": "2024-03-15 14:30:00"
  }
}
```

---

### 3.4.3 修改公司信息

**PUT** `/api/company/mine`

**请求参数**:

```json
{
  "tagId": 2001,
  "name": "某某科技有限公司",
  "size": "500~999人",
  "address": "北京市朝阳区建国路88号SOHO现代城A座1501",
  "description": "公司成立于2020年，专注于企业级软件开发与云计算服务...",
  "logo": "https://example.com/logo-new.png"
}
```

| 字段        | 类型   | 必填 | 说明                       |
| ----------- | ------ | -------------------------- |
| tagId       | Long   | 否   | 企业标签ID                 |
| name        | String | 否   | 企业名称                   |
| size        | String | 否   | 企业规模                   |
| address     | String | 否   | 公司地址                   |
| description | String | 否   | 企业简介                   |
| logo        | String | 否   | 企业Logo URL               |

**响应示例**:

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": null
}
```

---

### 3.4.4 查看（用户表）HR信息

**GET** `/api/user/info`

userId后端通过UserContext.getUserId()获取

**响应示例**:

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "id": 5,
    "role": 2,
    "username": "hr_zhangsan",
    "password": "***",
    "name": "张三",
    "phone": "13800138000",
    "email": "zhangsan@company.com",
    "avatar": "https://example.com/avatar.jpg",
    "createdAt": "2024-01-01 10:00:00",
    "updatedAt": "2024-03-15 14:30:00"
  }
}
```

---

### 3.4.5 修改（用户表）HR信息

**PUT** `/api/user/info`

userId后端通过UserContext.getUserId()获取

**请求参数**:

```json
{
  "username": "hr_zhangsan",
  "password": "newPassword123",
  "name": "张三",
  "phone": "13800138000",
  "email": "zhangsan@company.com",
  "avatar": "https://example.com/avatar.jpg"
}
```

| 字段     | 类型   | 必填 | 说明         |
| -------- | ------ | ------------ | ------------ |
| username | String | 是   | 用户名       |
| password | String | 是   | 密码         |
| name     | String | 否   | 姓名         |
| phone    | String | 否   | 手机号       |
| email    | String | 否   | 邮箱         |
| avatar   | String | 否   | 头像URL      |

**响应示例**:

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": null
}


```



















