CREATE DATABASE IF NOT EXISTS `amu_takeout`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `amu_takeout`;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `order_detail`;
DROP TABLE IF EXISTS `orders`;
DROP TABLE IF EXISTS `shopping_cart`;
DROP TABLE IF EXISTS `address_book`;
DROP TABLE IF EXISTS `setmeal_dish`;
DROP TABLE IF EXISTS `setmeal`;
DROP TABLE IF EXISTS `dish_flavor`;
DROP TABLE IF EXISTS `dish`;
DROP TABLE IF EXISTS `category`;
DROP TABLE IF EXISTS `emp`;
DROP TABLE IF EXISTS `user`;

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE `emp` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(64) NOT NULL COMMENT '用户名',
  `password` varchar(128) NOT NULL COMMENT '密码',
  `name` varchar(64) NOT NULL COMMENT '姓名',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `gender` tinyint DEFAULT 1 COMMENT '性别: 1男 2女',
  `id_number` varchar(32) DEFAULT NULL COMMENT '身份证号',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0禁用',
  `image` varchar(255) DEFAULT NULL COMMENT '头像',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_emp_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工表';

CREATE TABLE `category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(64) NOT NULL COMMENT '分类名称',
  `type` tinyint NOT NULL COMMENT '类型: 1菜品 2套餐',
  `sort` int NOT NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0禁用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分类表';

CREATE TABLE `dish` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(64) NOT NULL COMMENT '菜品名称',
  `category_id` bigint NOT NULL COMMENT '分类id',
  `price` decimal(10,2) NOT NULL COMMENT '价格',
  `image` varchar(255) DEFAULT NULL COMMENT '图片',
  `description` varchar(255) DEFAULT NULL COMMENT '描述',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 1起售 0停售',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_dish_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

CREATE TABLE `dish_flavor` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dish_id` bigint NOT NULL COMMENT '菜品id',
  `name` varchar(64) NOT NULL COMMENT '口味名称',
  `value` varchar(255) NOT NULL COMMENT '口味值',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_dish_flavor_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品口味表';

CREATE TABLE `setmeal` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `category_id` bigint NOT NULL COMMENT '分类id',
  `name` varchar(64) NOT NULL COMMENT '套餐名称',
  `price` decimal(10,2) NOT NULL COMMENT '价格',
  `image` varchar(255) DEFAULT NULL COMMENT '图片',
  `description` varchar(255) DEFAULT NULL COMMENT '描述',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 1起售 0停售',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_setmeal_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='套餐表';

CREATE TABLE `setmeal_dish` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `setmeal_id` bigint NOT NULL COMMENT '套餐id',
  `dish_id` bigint NOT NULL COMMENT '菜品id',
  `name` varchar(64) NOT NULL COMMENT '菜品名称',
  `price` decimal(10,2) NOT NULL COMMENT '菜品价格',
  `copies` int NOT NULL DEFAULT 1 COMMENT '份数',
  PRIMARY KEY (`id`),
  KEY `idx_setmeal_dish_setmeal_id` (`setmeal_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='套餐菜品关系表';

CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `openid` varchar(128) DEFAULT NULL COMMENT '微信openid',
  `name` varchar(64) DEFAULT NULL COMMENT '昵称',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_openid` (`openid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

CREATE TABLE `address_book` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户id',
  `consignee` varchar(64) NOT NULL COMMENT '收货人',
  `sex` tinyint DEFAULT 1 COMMENT '性别: 1男 0女',
  `phone` varchar(20) NOT NULL COMMENT '手机号',
  `detail` varchar(255) NOT NULL COMMENT '详细地址',
  `is_default` tinyint NOT NULL DEFAULT 0 COMMENT '是否默认: 1是 0否',
  PRIMARY KEY (`id`),
  KEY `idx_address_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址簿表';

CREATE TABLE `shopping_cart` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户id',
  `dish_id` bigint DEFAULT NULL COMMENT '菜品id',
  `setmeal_id` bigint DEFAULT NULL COMMENT '套餐id',
  `dish_flavor` varchar(255) DEFAULT NULL COMMENT '菜品口味',
  `number` int NOT NULL DEFAULT 1 COMMENT '数量',
  `amount` decimal(10,2) NOT NULL DEFAULT 0.00 COMMENT '金额',
  PRIMARY KEY (`id`),
  KEY `idx_cart_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `number` varchar(64) NOT NULL COMMENT '订单号',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '订单状态',
  `consignee` varchar(64) DEFAULT NULL COMMENT '收货人快照',
  `address` varchar(255) DEFAULT NULL COMMENT '地址快照',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号快照',
  `user_id` bigint NOT NULL COMMENT '用户id',
  `address_book_id` bigint DEFAULT NULL COMMENT '地址id',
  `amount` decimal(10,2) NOT NULL DEFAULT 0.00 COMMENT '订单金额',
  `pay_status` tinyint NOT NULL DEFAULT 0 COMMENT '支付状态: 1已支付 0未支付',
  `order_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
  `pay_method` tinyint DEFAULT 1 COMMENT '支付方式',
  `tableware_number` int DEFAULT 1 COMMENT '餐具数量',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_orders_number` (`number`),
  KEY `idx_orders_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

CREATE TABLE `order_detail` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_id` bigint NOT NULL COMMENT '订单id',
  `dish_id` bigint DEFAULT NULL COMMENT '菜品id',
  `setmeal_id` bigint DEFAULT NULL COMMENT '套餐id',
  `name` varchar(64) NOT NULL COMMENT '商品名称',
  `number` int NOT NULL DEFAULT 1 COMMENT '数量',
  `amount` decimal(10,2) NOT NULL DEFAULT 0.00 COMMENT '金额',
  PRIMARY KEY (`id`),
  KEY `idx_order_detail_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

INSERT INTO `emp` (`id`, `username`, `password`, `name`, `phone`, `gender`, `id_number`, `status`, `image`)
VALUES
(1, 'admin', '123456', '管理员', '13800138000', 1, '110101199001011234', 1, NULL),
(2, 'chef01', '123456', '后厨员工', '13800138001', 1, '110101199202022345', 1, NULL);

INSERT INTO `category` (`id`, `name`, `type`, `sort`, `status`)
VALUES
(1, '热销菜品', 1, 1, 1),
(2, '清爽轻食', 1, 2, 1),
(3, '经典套餐', 2, 3, 1);

INSERT INTO `dish` (`id`, `name`, `category_id`, `price`, `image`, `description`, `status`)
VALUES
(1, '宫保鸡丁', 1, 28.00, NULL, '经典家常口味', 1),
(2, '牛油果沙拉', 2, 32.00, NULL, '清爽轻食', 1),
(3, '番茄炒蛋', 1, 16.00, NULL, '下饭家常菜', 1);

INSERT INTO `dish_flavor` (`dish_id`, `name`, `value`)
VALUES
(1, '辣度', '["不辣","微辣","中辣"]'),
(2, '酱汁', '["油醋汁","芝麻酱"]');

INSERT INTO `setmeal` (`id`, `category_id`, `name`, `price`, `image`, `description`, `status`)
VALUES
(1, 3, '单人工作餐', 39.00, NULL, '一荤一素一主食', 1),
(2, 3, '双人经典套餐', 68.00, NULL, '适合两人分享', 1);

INSERT INTO `setmeal_dish` (`setmeal_id`, `dish_id`, `name`, `price`, `copies`)
VALUES
(1, 1, '宫保鸡丁', 28.00, 1),
(1, 3, '番茄炒蛋', 16.00, 1),
(2, 1, '宫保鸡丁', 28.00, 1),
(2, 2, '牛油果沙拉', 32.00, 1);

INSERT INTO `user` (`id`, `openid`, `name`, `phone`)
VALUES
(1, 'mock-openid', '演示用户', '13800000000'),
(2, 'mock-2', '张三', '13800000001');

INSERT INTO `address_book` (`id`, `user_id`, `consignee`, `sex`, `phone`, `detail`, `is_default`)
VALUES
(1, 1, '演示用户', 1, '13800000000', '北京市朝阳区幸福路100号', 1),
(2, 1, '演示用户', 1, '13800000000', '北京市海淀区春风小区3号楼1201', 0);

INSERT INTO `shopping_cart` (`id`, `user_id`, `dish_id`, `setmeal_id`, `dish_flavor`, `number`, `amount`)
VALUES
(1, 1, 1, NULL, '微辣', 1, 28.00),
(2, 1, NULL, 1, NULL, 1, 39.00);

INSERT INTO `orders` (`id`, `number`, `status`, `user_id`, `address_book_id`, `amount`, `pay_status`, `order_time`)
VALUES
(1, '202605290001', 2, 1, 1, 67.00, 1, '2026-05-29 12:00:00'),
(2, '202605290002', 5, 1, 1, 39.00, 1, '2026-05-29 13:00:00');

INSERT INTO `order_detail` (`order_id`, `dish_id`, `setmeal_id`, `name`, `number`, `amount`)
VALUES
(1, 1, NULL, '宫保鸡丁', 1, 28.00),
(1, NULL, 1, '单人工作餐', 1, 39.00),
(2, NULL, 1, '单人工作餐', 1, 39.00);
