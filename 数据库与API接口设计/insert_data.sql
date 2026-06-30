-- ============================================
-- 招聘系统测试数据（20条以上，全关联）
-- 约束：一个HR只能关联一家公司
-- ============================================

-- ---------- 1. 用户表 ----------
-- ID=1: 求职者 lucy, ID=2: HR hr(腾讯)
-- 每家公司一个独立HR账号
INSERT INTO user (id, role, username, password, name, phone, email) VALUES
(1,  1, 'lucy',       '123456', 'Lucy Wang',   '13900139001', 'lucy@example.com'),
(2,  2, 'hr',         '123456', '李HR',         '13800138002', 'hr@tencent.com'),
(3,  1, 'zhangsan',   '123456', '张三',         '13800138003', 'zhangsan@example.com'),
(4,  1, 'lisi',       '123456', '李四',         '13800138004', 'lisi@example.com'),
(5,  1, 'wangwu',     '123456', '王五',         '13800138005', 'wangwu@example.com'),
(6,  2, 'hr_ali',     '123456', '赵HR',         '13800138006', 'hr@alibaba.com'),
(7,  2, 'hr_bytedance','123456', '王HR',        '13800138007', 'hr@bytedance.com'),
(8,  2, 'hr_huawei',  '123456', '陈HR',         '13800138008', 'hr@huawei.com'),
(9,  2, 'hr_cmb',     '123456', '孙HR',         '13800138009', 'hr@cmbchina.com');

-- ---------- 2. 企业标签表 ----------
INSERT INTO company_tag (id, tag_name) VALUES
(1, '互联网/IT'),
(2, '金融/银行'),
(3, '制造业'),
(4, '教育培训'),
(5, '医疗健康');

-- ---------- 3. 岗位标签表 ----------
INSERT INTO job_tag (id, tag_name) VALUES
(1, '技术开发'),
(2, '产品设计'),
(3, '市场营销'),
(4, '运营管理'),
(5, '财务会计');

-- ---------- 4. 企业表（每个公司关联独立HR）----------
INSERT INTO company (id, tag_id, name, size, address, description, logo, hr_id) VALUES
(1, 1, '腾讯科技有限公司',      '10000人以上',    '深圳市南山区科技园南路1号腾讯大厦',          '腾讯成立于1998年，是中国领先的互联网科技公司，业务涵盖社交、游戏、金融科技、云计算等领域。',           'https://ui-avatars.com/api/?name=TX&background=12B886&color=fff&size=128&rounded=true&bold=true',  2),
(2, 1, '阿里巴巴集团',          '10000人以上',    '杭州市余杭区文一西路969号阿里巴巴西溪园区',   '阿里巴巴集团创立于1999年，是全球领先的电子商务和数字经济体，业务覆盖零售、物流、云计算等。',             'https://ui-avatars.com/api/?name=ALI&background=FF6A00&color=fff&size=128&rounded=true&bold=true',6),
(3, 1, '字节跳动',              '5000-10000人',  '北京市海淀区北三环中路43号院',               '字节跳动成立于2012年，旗下产品包括抖音、今日头条、飞书等，是全球最具价值的初创企业之一。',                 'https://ui-avatars.com/api/?name=BD&background=000000&color=fff&size=128&rounded=true&bold=true', 7),
(4, 3, '华为技术有限公司',      '100000+人',     '深圳市龙岗区坂田华为基地',                  '华为是全球领先的ICT基础设施和智能终端提供商，在通信网络、云计算、人工智能等领域具有核心竞争力。',            'https://ui-avatars.com/api/?name=HW&background=E60012&color=fff&size=128&rounded=true&bold=true', 8),
(5, 2, '招商银行股份有限公司',  '50000-100000人','深圳市福田区深南大道7088号招商银行大厦',       '招商银行是中国第一家完全由企业法人持股的股份制商业银行，以科技创新驱动零售银行业务发展。',                   'https://ui-avatars.com/api/?name=CMB&background=C7000B&color=fff&size=128&rounded=true&bold=true',9);

-- ---------- 5. 岗位表 ----------
INSERT INTO job (id, tag_id, company_id, title, salary_min, salary_max, location, experience, education, headcount, description, requirements) VALUES
(1,  1, 1, '高级Java开发工程师',   25000.00, 40000.00, '深圳·南山区', '3-5年',   '本科及以上', 3,
 '负责核心业务系统的后端开发与架构设计，参与技术方案评审和代码Review，推动系统性能优化和技术升级。',
 '熟练掌握Java/Spring Boot/MyBatis，熟悉分布式系统设计，有高并发项目经验，具备良好的沟通协作能力。'),
(2,  1, 1, '前端开发工程师',       18000.00, 30000.00, '深圳·南山区', '1-3年',   '本科及以上', 2,
 '负责Web端和移动端H5页面开发，与设计师和后端工程师紧密配合，优化前端性能和用户体验。',
 '精通HTML/CSS/JavaScript，熟悉Vue或React框架，了解Webpack等构建工具，有良好的代码规范意识。'),
(3,  1, 2, 'Java后端开发工程师',   20000.00, 35000.00, '杭州·余杭区', '2-4年',   '本科及以上', 5,
 '参与电商平台核心模块的开发和维护，负责接口设计与实现，保障系统稳定性和高性能运行。',
 '扎实的Java基础，熟悉Spring Cloud微服务架构，熟悉MySQL优化和Redis缓存，有电商行业经验优先。'),
(4,  2, 2, 'UI/UX设计师',          15000.00, 25000.00, '杭州·余杭区', '2-5年',   '本科及以上', 2,
 '负责产品的界面设计和用户体验优化，输出高质量的设计稿和交互原型，建立并维护设计规范体系。',
 '精通Figma/Sketch等设计工具，具备优秀的审美能力和用户思维，有完整的项目设计经验。'),
(5,  1, 3, 'Go语言开发工程师',     22000.00, 38000.00, '北京·海淀区', '2-4年',   '本科及以上', 3,
 '负责推荐系统和内容分发服务的后端开发，参与大规模分布式系统的设计和优化。',
 '精通Go语言，熟悉gRPC和微服务架构，对高并发、低延迟系统有深入理解，有Kubernetes使用经验者优先。'),
(6,  3, 3, '市场营销专员',         12000.00, 20000.00, '北京·海淀区', '1-3年',   '本科及以上', 4,
 '负责产品推广活动的策划与执行，管理社交媒体账号运营，分析市场数据并制定营销策略。',
 '具备出色的文案撰写能力，熟悉主流新媒体平台运营规则，有成功的活动策划案例优先。'),
(7,  1, 4, '嵌入式软件开发工程师', 20000.00, 35000.00, '深圳·龙岗区', '3-5年',   '硕士及以上', 2,
 '负责通信设备和智能终端的嵌入式软件研发，参与底层驱动开发和系统移植工作。',
 '精通C/C++编程，熟悉Linux内核和ARM架构，有通信协议栈开发经验，英语读写能力良好。'),
(8,  4, 4, '项目经理',             18000.00, 28000.00, '深圳·龙岗区', '5年以上', '本科及以上', 1,
 '负责软件项目的整体规划、进度控制和风险管理，协调跨部门资源确保项目按时交付。',
 '持有PMP证书优先，具备大型项目管理经验，优秀的沟通协调能力和团队领导力。'),
(9,  5, 5, '财务分析师',           15000.00, 25000.00, '深圳·福田区', '2-4年',   '本科及以上', 2,
 '负责财务报表编制和分析，支持业务决策提供数据洞察，参与预算管理和成本控制工作。',
 '持有CPA/CFA证书优先，精通Excel和SQL，熟悉银行业务流程，具备数据分析能力。'),
(10, 1, 5, '金融科技开发工程师',   22000.00, 36000.00, '深圳·福田区', '3-5年',   '本科及以上', 3,
 '负责银行核心交易系统和风控平台的开发，保障金融交易的准确性和系统的高可用性。',
 '扎实的Java基础，熟悉Spring Boot和Dubbo框架，了解分布式事务和消息队列，有金融行业背景优先。');

-- ---------- 6. 简历表（严格按照 ResumeContentDTO 字段）----------
INSERT INTO resume (id, jobseeker_id, title, content) VALUES
(1, 1, 'Java开发工程师 - 主简历',
 '{"name":"Lucy Wang","gender":"女","phone":"13900139001","email":"lucy@example.com","age":25,"education":{"school":"北京大学","major":"计算机科学与技术","degree":"本科","startDate":"2017-09","endDate":"2021-06"},"workExperience":[{"company":"某某科技有限公司","position":"Java开发工程师","startDate":"2021-07","endDate":"2023-06","description":"负责后端开发工作，参与电商平台核心模块的设计与实现"}],"projectExperience":[{"name":"招聘系统","role":"后端开发","startDate":"2022-01","endDate":"2022-06","description":"参与系统设计与开发，完成用户管理和岗位搜索功能"}],"skills":["Java","Spring Boot","MySQL","Redis","Vue"],"selfEvaluation":"热爱编程，学习能力强，具有良好的团队合作精神和沟通能力"}'),

(2, 3, '张三 - Java开发简历',
 '{"name":"张三","gender":"男","phone":"13800138003","email":"zhangsan@example.com","age":27,"education":{"school":"清华大学","major":"软件工程","degree":"硕士","startDate":"2019-09","endDate":"2022-06"},"workExperience":[{"company":"百度在线","position":"高级Java工程师","startDate":"2022-07","endDate":"2024-12","description":"负责搜索引擎后端服务开发，日均处理千万级请求"}],"projectExperience":[{"name":"分布式搜索引擎","role":"核心开发","startDate":"2023-01","endDate":"2023-08","description":"主导索引分片和查询优化，提升检索效率40%"}],"skills":["Java","Spring Cloud","Elasticsearch","Kafka","Docker"],"selfEvaluation":"技术功底扎实，对分布式系统有深入研究"}'),

(3, 4, '李四 - 前端开发简历',
 '{"name":"李四","gender":"女","phone":"13800138004","email":"lisi@example.com","age":24,"education":{"school":"浙江大学","major":"数字媒体技术","degree":"本科","startDate":"2018-09","endDate":"2022-06"},"workExperience":[{"company":"网易互娱","position":"前端开发工程师","startDate":"2022-07","endDate":"2024-03","description":"负责游戏官网和管理后台的前端开发"}],"projectExperience":[{"name":"游戏社区App","role":"前端负责人","startDate":"2023-04","endDate":"2023-11","description":"使用React Native开发跨平台移动应用"}],"skills":["Vue","React","TypeScript","Node.js","Webpack"],"selfEvaluation":"热爱前端技术，注重用户体验，追求代码质量"}'),

(4, 5, '王五 - 产品经理简历',
 '{"name":"王五","gender":"男","phone":"13800138005","email":"wangwu@example.com","age":29,"education":{"school":"复旦大学","major":"工商管理","degree":"硕士","startDate":"2017-09","endDate":"2020-06"},"workExperience":[{"company":"美团","position":"产品经理","startDate":"2020-08","endDate":"2024-06","description":"负责外卖商家端产品规划与迭代"}],"projectExperience":[{"name":"商家经营分析平台","role":"产品负责人","startDate":"2022-03","endDate":"2022-10","description":"从0到1搭建数据分析产品，服务50万+商家"}],"skills":["Axure","SQL","Python","数据分析","PRD撰写"],"selfEvaluation":"逻辑清晰，数据敏感，善于发现用户痛点并转化为产品方案"}');

-- ---------- 7. 投递记录表 ----------
INSERT INTO application (id, job_id, resume_id, jobseeker_id, status) VALUES
(1,  1, 1, 1, 2),
(2,  2, 1, 1, 2),
(3,  3, 1, 1, 1),
(4,  5, 1, 1, 1),
(5,  7, 1, 1, 2),
(6, 10, 1, 1, 1),
(7,  1, 2, 3, 2),
(8,  3, 2, 3, 2),
(9,  7, 2, 3, 1),
(10, 2, 4, 4, 2),
(11, 4, 4, 4, 1),
(12, 6, 4, 4, 1),
(13, 9, 5, 5, 2),
(14, 8, 5, 5, 1);

-- ---------- 8. 面试表（contact_person 对应各公司HR姓名）----------
INSERT INTO interview (id, application_id, interview_time, interview_location, contact_person, contact_phone, comment, status) VALUES
(1,  1, '2025-05-15 14:00:00', '深圳市南山区科技园腾讯大厦A座302会议室', '李HR', '13800138002', '候选人技术基础扎实，对Spring Boot有深入了解，沟通表达清晰', 3),
(2,  2, '2025-05-16 10:00:00', '深圳市南山区科技园腾讯大厦B座205会议室', '李HR', '13800138002', '前端基础尚可，但Vue组件化经验不足，建议加强实战练习', 4),
(3,  5, '2025-05-18 15:30:00', '深圳市龙岗区坂田华为基地F3培训室',       '陈HR', '13800138008', '嵌入式开发经验丰富，C++功底扎实，符合岗位要求', 3),
(4,  7, '2025-05-20 09:30:00', '杭州市余杭区阿里巴巴西溪园区C6会议室',     '赵HR', '13800138006', 'Java基础良好，有微服务经验，面试表现优秀', 3),
(5, 10, '2025-05-22 14:00:00', '深圳市福田区深南大道招商银行大厦1208室',   '孙HR', '13800138009', '金融科技方向匹配度高，对银行业务有一定了解', 1),
(6, 13, '2025-05-25 11:00:00', '深圳市福田区深南大道招商银行大厦1503室',   '孙HR', '13800138009', NULL, 0);

-- ---------- 9. 招聘数据统计表 ----------
INSERT INTO recruitment_stat (id, company_id, job_id, date, application_count, resume_count, interview_count, offer_count) VALUES
(1,  1, 1,  '2025-05-01', 15, 28, 5, 2),
(2,  1, 2,  '2025-05-01', 22, 35, 8, 3),
(3,  1, NULL,'2025-05-01', 37, 63, 13, 5),
(4,  2, 3,  '2025-05-01', 18, 42, 6, 2),
(5,  2, 4,  '2025-05-01', 12, 24, 4, 1),
(6,  2, NULL,'2025-05-01', 30, 66, 10, 3),
(7,  3, 5,  '2025-05-01', 20, 38, 7, 3),
(8,  3, 6,  '2025-05-01', 25, 45, 9, 4),
(9,  4, 7,  '2025-05-01', 10, 22, 3, 1),
(10, 4, 8,  '2025-05-01', 8,  16, 2, 1),
(11, 5, 9,  '2025-05-01', 14, 30, 5, 2),
(12, 5, 10, '2025-05-01', 16, 34, 6, 2);
