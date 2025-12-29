-- OpenGauss 测试数据插入脚本
-- 用于汽车管理系统测试
-- 根据实际表结构创建

-- 1. 插入厂商数据（CS表）
INSERT INTO CS (CS_NO, CS_NAME, CS_ADD, CAR_AMOUNT, INT_PRICE) VALUES
('CS001', '比亚迪汽车', '深圳', 100, 150000.00),
('CS002', '特斯拉', '上海', 50, 300000.00),
('CS003', '蔚来汽车', '合肥', 80, 350000.00);

-- 2. 插入车辆数据（CAR表）
INSERT INTO CAR (CAR_NO, CAR_NAME, CS_NO, PRICE) VALUES
('CAR001', '比亚迪汉EV', 'CS001', 249000.00),
('CAR002', '比亚迪唐DM', 'CS001', 279000.00),
('CAR003', 'Model 3', 'CS002', 299000.00),
('CAR004', 'Model Y', 'CS002', 339000.00),
('CAR005', '蔚来ES6', 'CS003', 358000.00),
('CAR006', '蔚来ET7', 'CS003', 448000.00);

-- 3. 插入客户数据（K表）
-- 注意：K_ADD字段是CHAR(20)，地址需要控制在20个字符以内
INSERT INTO K (K_NO, K_NAME, K_SEX, K_AGE, K_TEL, K_ADD) VALUES
('K001', '张三', '男', 35, '13800138001', '北京朝阳区'),
('K002', '李四', '女', 28, '13800138002', '上海浦东新区'),
('K003', '王五', '男', 42, '13800138003', '广州天河区'),
('K004', '赵六', '女', 31, '13800138004', '深圳南山区');

-- 4. 插入仓库数据（CK表）
INSERT INTO CK (CK_NO, CS_NO, INT_AMOUNT, OUT_AMOUNT, REMAIN_AMOUNT) VALUES
('CK001', 'CS001', 50, 20, 30),
('CK002', 'CS001', 30, 10, 20),
('CK003', 'CS002', 25, 5, 20),
('CK004', 'CS003', 40, 15, 25);

-- 5. 插入订单数据（D表）
-- 注意：D_ADD字段是CHAR(10)，在UTF-8编码下，一个中文字符占3字节，所以最多只能存储约3个中文字符
INSERT INTO D (D_NO, K_NO, CS_NO, CAR_NO, D_DATA, H_DATA, D_ADD) VALUES
('D001', 'K001', 'CS001', 'CAR001', '2024-01-15', '2024-02-01', '北京'),
('D002', 'K002', 'CS001', 'CAR002', '2024-01-20', NULL, '上海'),
('D003', 'K003', 'CS002', 'CAR003', '2024-02-01', '2024-02-15', '广州'),
('D004', 'K004', 'CS003', 'CAR005', '2024-02-10', NULL, '深圳'),
('D005', 'K001', 'CS002', 'CAR004', '2024-02-20', NULL, '北京');

-- 6. 插入销售数据（CX表）
INSERT INTO CX (CAR_NO, CS_NO, SALE_AMOUNT, CAR_MONEY, H_MONEY) VALUES
('CAR001', 'CS001', 20, 3000000.00, 4980000.00),
('CAR002', 'CS001', 10, 1500000.00, 2790000.00),
('CAR003', 'CS002', 5, 1500000.00, 1495000.00),
('CAR004', 'CS002', 3, 900000.00, 1017000.00),
('CAR005', 'CS003', 15, 5250000.00, 5370000.00);

-- 7. 插入系统用户数据（sys_user表）
-- 注意：客户用户的rel_no应该对应K表中的K_NO
-- 如果admin用户已存在，可以跳过或使用INSERT ... ON CONFLICT DO NOTHING
INSERT INTO sys_user (user_id, password, role, rel_no, status) VALUES
('ware1', 'ware123', 'WAREHOUSE', '', 1),
('cs001', 'cs00123', 'MANUFACTURER', 'CS001', 1),
('cs002', 'cs00234', 'MANUFACTURER', 'CS002', 1),
('cs003', 'cs00345', 'MANUFACTURER', 'CS003', 1),
('k001', 'k00123', 'CUSTOMER', 'K001', 1),
('k002', 'k00234', 'CUSTOMER', 'K002', 1),
('k003', 'k00345', 'CUSTOMER', 'K003', 1),
('k004', 'k00456', 'CUSTOMER', 'K004', 1)
ON CONFLICT (user_id) DO NOTHING;

-- 如果admin用户不存在，可以单独插入：
-- INSERT INTO sys_user (user_id, password, role, rel_no, status) 
-- VALUES ('admin', 'admin123', 'ADMIN', '', 1)
-- ON CONFLICT (user_id) DO NOTHING;

-- 注意：
-- 1. 日期格式使用 'YYYY-MM-DD' 格式
-- 2. 客户编号在K表中是K_NO，在sys_user表中rel_no对应K_NO
-- 3. 厂商编号在CS表中是CS_NO，在sys_user表中rel_no对应CS_NO
-- 4. 如果数据已存在，请先删除或使用 INSERT ... ON CONFLICT 语句
-- 5. 建议先执行查询确认表结构：SELECT * FROM CS LIMIT 1;

