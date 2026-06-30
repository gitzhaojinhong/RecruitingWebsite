create table application
(
    id           bigint auto_increment
        primary key,
    job_id       bigint                             not null,
    resume_id    bigint                             not null,
    jobseeker_id bigint                             not null,
    status       int      default 1                 null comment '状态：1-待处理，2-已查看',
    created_at   datetime default CURRENT_TIMESTAMP null,
    updated_at   datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP
)
    comment '投递记录表';

create table company
(
    id          bigint auto_increment
        primary key,
    name        varchar(100)                       not null,
    size        varchar(50)                        not null,
    address     varchar(255)                       not null,
    description varchar(1024)                      null,
    logo        varchar(255)                       null,
    hr_id       bigint                             not null,
    created_at  datetime default CURRENT_TIMESTAMP null,
    updated_at  datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    tag_id      bigint                             null comment '标签类型',
    constraint name
        unique (name)
)
    comment '企业表';

create table company_tag
(
    id         bigint auto_increment
        primary key,
    tag_name   varchar(50)                        not null,
    created_at datetime default CURRENT_TIMESTAMP null,
    updated_at datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP
)
    comment '企业标签表';

create table interview
(
    id                 bigint auto_increment
        primary key,
    application_id     bigint                             not null,
    interview_time     datetime                           not null,
    interview_location varchar(255)                       not null,
    contact_person     varchar(50)                        not null,
    contact_phone      varchar(20)                        not null,
    comment            varchar(1024)                      null,
    created_at         datetime default CURRENT_TIMESTAMP null,
    updated_at         datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    status             int                                null comment '状态：0：待参加，1：确认参加，2：放弃参加，3：面试通过，4：面试淘汰'
)
    comment '面试表';

create table job
(
    id           bigint auto_increment
        primary key,
    company_id   bigint                             not null,
    title        varchar(100)                       not null,
    salary_min   decimal(10, 2)                     not null,
    salary_max   decimal(10, 2)                     not null,
    location     varchar(100)                       not null,
    experience   varchar(50)                        not null,
    education    varchar(50)                        not null,
    headcount    int                                not null,
    description  varchar(1024)                      not null,
    requirements varchar(1024)                      not null,
    created_at   datetime default CURRENT_TIMESTAMP null,
    updated_at   datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    tag_id       bigint                             not null comment '标签类型'
)
    comment '岗位表';

create table job_tag
(
    id         bigint auto_increment
        primary key,
    tag_name   varchar(50)                        not null,
    created_at datetime default CURRENT_TIMESTAMP null,
    updated_at datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP
)
    comment '岗位标签表';

create table recruitment_stat
(
    id                bigint auto_increment
        primary key,
    company_id        bigint                             not null,
    job_id            bigint                             null,
    date              date                               not null,
    application_count int      default 0                 null,
    resume_count      int      default 0                 null,
    interview_count   int      default 0                 null,
    offer_count       int      default 0                 null,
    created_at        datetime default CURRENT_TIMESTAMP null,
    updated_at        datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP
)
    comment '招聘数据统计表';

create table resume
(
    id           bigint auto_increment
        primary key,
    jobseeker_id bigint                             not null,
    title        varchar(100)                       not null,
    content      varchar(1024)                      not null,
    created_at   datetime default CURRENT_TIMESTAMP null,
    updated_at   datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP
)
    comment '简历表';

create table user
(
    id         bigint auto_increment
        primary key,
    role       int                                null comment '身份(1:应聘者，2:HR)',
    username   varchar(50)                        not null,
    password   varchar(100)                       not null,
    name       varchar(50)                        null,
    phone      varchar(20)                        null,
    email      varchar(100)                       null,
    avatar     varchar(255)                       null,
    created_at datetime default CURRENT_TIMESTAMP null,
    updated_at datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    constraint username
        unique (username)
)
    comment '用户表';

