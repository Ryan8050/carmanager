-- OpenGauss 删除测试数据脚本
-- 按照外键依赖关系的逆序删除数据，避免外键约束错误

-- 1. 删除订单数据（D表）- 依赖K、CS、CAR表
DELETE FROM D;

-- 2. 删除销售数据（CX表）- 依赖CAR、CS表
DELETE FROM CX;

-- 3. 删除仓库数据（CK表）- 依赖CS表
DELETE FROM CK;

-- 4. 删除车辆数据（CAR表）- 依赖CS表
DELETE FROM CAR;

-- 5. 删除客户数据（K表）- 独立表
DELETE FROM K;

-- 6. 删除厂商数据（CS表）- 独立表
DELETE FROM CS;

-- 7. 删除系统用户数据（sys_user表）- 独立表
-- 注意：保留管理员账户，只删除测试用户
DELETE FROM sys_user WHERE user_id IN ('ware1', 'cs001', 'cs002', 'cs003', 'k001', 'k002', 'k003', 'k004');

-- 如果需要删除所有用户（包括admin），取消下面的注释
-- DELETE FROM sys_user;

-- 注意：
-- 1. 此脚本会删除所有表中的数据，请谨慎使用
-- 2. 如果表中有外键约束，必须按照依赖关系的逆序删除
-- 3. 删除后表结构仍然保留，只是数据被清空
-- 4. 如果需要重置自增序列（如果有），请单独执行：ALTER SEQUENCE sequence_name RESTART WITH 1;

