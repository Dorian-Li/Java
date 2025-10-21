
-- 创建库
create database if not exists Test;

-- 切换库
use Test;

-- 测试表
create table if not exists test1
(
    id             bigint auto_increment comment 'id' primary key,
    name           varchar(255)                      not null comment '名字',
    money       decimal(5, 1)                      not null comment '余额'

    ) comment '测试表';
