DROP DATABASE IF EXISTS delivery;
CREATE DATABASE IF NOT EXISTS delivery;

USE delivery;

DROP TABLE IF EXISTS users;
CREATE TABLE IF NOT EXISTS users
(
    id        varchar(64)  NOT NULL COMMENT '主键',
    name      varchar(50)  DEFAULT NULL COMMENT '姓名',
    phone     varchar(100) NOT NULL COMMENT '手机号',
    sex       varchar(1)   DEFAULT NULL COMMENT '性别 0女 1男 2第三性别 3未知 4保密',
    id_number varchar(18)  DEFAULT NULL COMMENT '身份证号',
    avatar    varchar(500) DEFAULT NULL COMMENT '头像',
    status    int(11)      DEFAULT '0' COMMENT '状态 0:禁用，1:正常',
    PRIMARY KEY (id)
) COMMENT ='用户表';

DROP TABLE IF EXISTS address_book;
CREATE TABLE IF NOT EXISTS address_book
(
    id            varchar(64) NOT NULL COMMENT '主键',
    user_id       varchar(64) NOT NULL COMMENT '用户id',
    consignee     varchar(50) NOT NULL COMMENT '收货人',
    sex           tinyint(4)  NOT NULL COMMENT '性别 0 女 1 男',
    phone         varchar(11) NOT NULL COMMENT '手机号',
    province_code varchar(12)          DEFAULT NULL COMMENT '省级区划编号',
    province_name varchar(32)          DEFAULT NULL COMMENT '省级名称',
    city_code     varchar(12)          DEFAULT NULL COMMENT '市级区划编号',
    city_name     varchar(32)          DEFAULT NULL COMMENT '市级名称',
    district_code varchar(12)          DEFAULT NULL COMMENT '区级区划编号',
    district_name varchar(32)          DEFAULT NULL COMMENT '区级名称',
    detail        varchar(200)         DEFAULT NULL COMMENT '详细地址',
    label         varchar(100)         DEFAULT NULL COMMENT '标签',
    is_default    tinyint(1)  NOT NULL DEFAULT '0' COMMENT '默认 0 否 1是',
    create_time   datetime    NOT NULL COMMENT '创建时间',
    update_time   datetime    NOT NULL COMMENT '更新时间',
    create_user   bigint(20)  NOT NULL COMMENT '创建人',
    update_user   bigint(20)  NOT NULL COMMENT '修改人',
    is_deleted    int(11)     NOT NULL DEFAULT '0' COMMENT '是否删除',
    PRIMARY KEY (id),
    foreign key (user_id) references users (id)

) COMMENT ='地址簿表';

DROP TABLE IF EXISTS category;
CREATE TABLE IF NOT EXISTS category
(
    id          varchar(64) NOT NULL COMMENT '主键',
    type        int(11)              DEFAULT NULL COMMENT '类型   1 菜品分类 2 套餐分类',
    name        varchar(64) NOT NULL COMMENT '分类名称',
    sort        int(11)     NOT NULL DEFAULT '0' COMMENT '顺序',
    create_time datetime    NOT NULL COMMENT '创建时间',
    update_time datetime    NOT NULL COMMENT '更新时间',
    create_user bigint(20)  NOT NULL COMMENT '创建人',
    update_user bigint(20)  NOT NULL COMMENT '修改人',
    PRIMARY KEY (id),
    UNIQUE KEY idx_category_name (name)
) COMMENT ='菜品分类表/套餐分类表';

DROP TABLE IF EXISTS dish;
CREATE TABLE IF NOT EXISTS dish
(
    id          varchar(64)  NOT NULL COMMENT '主键',
    name        varchar(64)  NOT NULL COMMENT '菜品名称',
    category_id varchar(64)  NOT NULL COMMENT '菜品分类id',
    price       decimal(10, 2)        DEFAULT NULL COMMENT '菜品价格',
    code        varchar(64)  NOT NULL COMMENT '商品码',
    image       varchar(200) NOT NULL COMMENT '图片',
    description varchar(400)          DEFAULT NULL COMMENT '描述信息',
    status      int(11)      NOT NULL DEFAULT '1' COMMENT '0 停售 1 起售',
    sort        int(11)      NOT NULL DEFAULT '0' COMMENT '顺序',
    create_time datetime     NOT NULL COMMENT '创建时间',
    update_time datetime     NOT NULL COMMENT '更新时间',
    create_user bigint(20)   NOT NULL COMMENT '创建人',
    update_user bigint(20)   NOT NULL COMMENT '修改人',
    is_deleted  int(11)      NOT NULL DEFAULT '0' COMMENT '是否删除',
    PRIMARY KEY (id),
    foreign key (category_id) references category (id),
    UNIQUE KEY idx_dish_name (name)
) COMMENT ='菜品表';

DROP TABLE IF EXISTS dish_flavor;
CREATE TABLE IF NOT EXISTS dish_flavor
(
    id          varchar(64) NOT NULL COMMENT '主键',
    dish_id     varchar(64) NOT NULL COMMENT '菜品',
    name        varchar(64) NOT NULL COMMENT '口味名称',
    value       varchar(500)         DEFAULT NULL COMMENT '口味数据list',
    create_time datetime    NOT NULL COMMENT '创建时间',
    update_time datetime    NOT NULL COMMENT '更新时间',
    create_user bigint(20)  NOT NULL COMMENT '创建人',
    update_user bigint(20)  NOT NULL COMMENT '修改人',
    is_deleted  int(11)     NOT NULL DEFAULT '0' COMMENT '是否删除',
    PRIMARY KEY (id),
    foreign key (dish_id) references dish (id)
) COMMENT ='菜品口味表';

DROP TABLE IF EXISTS employee;
CREATE TABLE IF NOT EXISTS employee
(
    id          varchar(64) NOT NULL COMMENT '主键',
    name        varchar(32) NOT NULL COMMENT '姓名',
    username    varchar(32) NOT NULL COMMENT '用户名',
    password    varchar(64) NOT NULL COMMENT '密码',
    phone       varchar(11) NOT NULL COMMENT '手机号',
    sex         varchar(2)  NOT NULL COMMENT '性别',
    id_number   varchar(18) NOT NULL COMMENT '身份证号',
    status      int(11)     NOT NULL DEFAULT '1' COMMENT '状态 0:禁用，1:正常',
    create_time datetime    NOT NULL COMMENT '创建时间',
    update_time datetime    NOT NULL COMMENT '更新时间',
    create_user bigint(20)  NOT NULL COMMENT '创建人',
    update_user bigint(20)  NOT NULL COMMENT '修改人',
    PRIMARY KEY (id),
    UNIQUE KEY idx_username (username)
) COMMENT ='员工表';

DROP TABLE IF EXISTS orders;
CREATE TABLE IF NOT EXISTS orders
(
    id              varchar(64)    NOT NULL COMMENT '主键',
    number          varchar(50)             DEFAULT NULL COMMENT '订单号',
    status          int(11)        NOT NULL DEFAULT '1' COMMENT '订单状态 1待付款，2待派送，3已派送，4已完成，5已取消',
    user_id         varchar(64)    NOT NULL COMMENT '下单用户',
    address_book_id varchar(64)    NOT NULL COMMENT '地址id',
    order_time      datetime       NOT NULL COMMENT '下单时间',
    checkout_time   datetime       NOT NULL COMMENT '结账时间',
    pay_method      int(11)        NOT NULL DEFAULT '1' COMMENT '支付方式 1微信,2支付宝',
    amount          decimal(10, 2) NOT NULL COMMENT '实收金额',
    remark          varchar(100)            DEFAULT NULL COMMENT '备注',
    phone           varchar(255)            DEFAULT NULL,
    address         varchar(255)            DEFAULT NULL,
    user_name       varchar(255)            DEFAULT NULL,
    consignee       varchar(255)            DEFAULT NULL,
    PRIMARY KEY (id),
    foreign key (user_id) references users (id),
    foreign key (address_book_id) references address_book (id)
) COMMENT ='订单表';

DROP TABLE IF EXISTS setmeal;
CREATE TABLE IF NOT EXISTS setmeal
(
    id          varchar(64)    NOT NULL COMMENT '主键',
    category_id varchar(64)    NOT NULL COMMENT '菜品分类id',
    name        varchar(64)    NOT NULL COMMENT '套餐名称',
    price       decimal(10, 2) NOT NULL COMMENT '套餐价格',
    status      int(11)                 DEFAULT NULL COMMENT '状态 0:停用 1:启用',
    code        varchar(32)             DEFAULT NULL COMMENT '编码',
    description varchar(512)            DEFAULT NULL COMMENT '描述信息',
    image       varchar(255)            DEFAULT NULL COMMENT '图片',
    create_time datetime       NOT NULL COMMENT '创建时间',
    update_time datetime       NOT NULL COMMENT '更新时间',
    create_user bigint(20)     NOT NULL COMMENT '创建人',
    update_user bigint(20)     NOT NULL COMMENT '修改人',
    is_deleted  int(11)        NOT NULL DEFAULT '0' COMMENT '是否删除',
    PRIMARY KEY (id),
    foreign key (category_id) references category (id),
    UNIQUE KEY idx_setmeal_name (name)
) COMMENT ='套餐表';


DROP TABLE IF EXISTS order_detail;
CREATE TABLE IF NOT EXISTS order_detail
(
    id          varchar(64)    NOT NULL COMMENT '主键',
    name        varchar(50)             DEFAULT NULL COMMENT '名字',
    image       varchar(100)            DEFAULT NULL COMMENT '图片',
    order_id    varchar(64)    NOT NULL COMMENT '订单id',
    dish_id     varchar(64)             DEFAULT NULL COMMENT '菜品id',
    setmeal_id  varchar(64)             DEFAULT NULL COMMENT '套餐id',
    dish_flavor varchar(50)             DEFAULT NULL COMMENT '口味',
    number      int(11)        NOT NULL DEFAULT '1' COMMENT '数量',
    amount      decimal(10, 2) NOT NULL COMMENT '金额',
    PRIMARY KEY (id),
    foreign key (order_id) references orders (id),
    foreign key (dish_id) references dish (id),
    foreign key (setmeal_id) references setmeal (id)
) COMMENT ='订单明细表';

DROP TABLE IF EXISTS setmeal_dish;
CREATE TABLE IF NOT EXISTS setmeal_dish
(
    id          varchar(64) NOT NULL COMMENT '主键',
    setmeal_id  varchar(64) NOT NULL COMMENT '套餐id ',
    dish_id     varchar(64) NOT NULL COMMENT '菜品id',
    name        varchar(32)          DEFAULT NULL COMMENT '菜品名称 （冗余字段）',
    price       decimal(10, 2)       DEFAULT NULL COMMENT '菜品原价（冗余字段）',
    copies      int(11)     NOT NULL COMMENT '份数',
    sort        int(11)     NOT NULL DEFAULT '0' COMMENT '排序',
    create_time datetime    NOT NULL COMMENT '创建时间',
    update_time datetime    NOT NULL COMMENT '更新时间',
    create_user bigint(20)  NOT NULL COMMENT '创建人',
    update_user bigint(20)  NOT NULL COMMENT '修改人',
    is_deleted  int(11)     NOT NULL DEFAULT '0' COMMENT '是否删除',
    PRIMARY KEY (id),
    foreign key (setmeal_id) references setmeal (id),
    foreign key (dish_id) references dish (id)
) COMMENT ='套餐菜品表';

DROP TABLE IF EXISTS shopping_cart;
CREATE TABLE IF NOT EXISTS shopping_cart
(
    id          varchar(64)    NOT NULL COMMENT '主键',
    name        varchar(50)             DEFAULT NULL COMMENT '名称',
    image       varchar(100)            DEFAULT NULL COMMENT '图片',
    user_id     varchar(64)    NOT NULL COMMENT '主键',
    dish_id     varchar(64)             DEFAULT NULL COMMENT '菜品id',
    setmeal_id  varchar(64)             DEFAULT NULL COMMENT '套餐id',
    dish_flavor varchar(50)             DEFAULT NULL COMMENT '口味',
    number      int(11)        NOT NULL DEFAULT '1' COMMENT '数量',
    amount      decimal(10, 2) NOT NULL COMMENT '金额',
    create_time datetime                DEFAULT NULL COMMENT '创建时间',
    PRIMARY KEY (id),
    foreign key (user_id) references users (id),
    foreign key (dish_id) references dish (id),
    foreign key (setmeal_id) references setmeal (id)
) COMMENT ='购物车表';

-- ==========================================
-- 外卖配送系统数据库索引优化脚本
-- ==========================================

USE delivery;

-- ==========================================
-- 1. user 表索引
-- ==========================================
-- 手机号用于登录查询
ALTER TABLE users
    ADD INDEX idx_phone (phone);

-- 状态用于筛选有效用户
ALTER TABLE users
    ADD INDEX idx_status (status);

-- ==========================================
-- 2. address_book 表索引
-- ==========================================
-- 用户ID外键索引（最常用的查询条件）
ALTER TABLE address_book
    ADD INDEX idx_user_id (user_id);

-- 默认地址查询（用户查询默认地址）
ALTER TABLE address_book
    ADD INDEX idx_user_default (user_id, is_default);

-- 逻辑删除标记
ALTER TABLE address_book
    ADD INDEX idx_is_deleted (is_deleted);

-- ==========================================
-- 3. category 表索引
-- ==========================================
-- 类型和排序的组合查询（按类型查询并排序）
ALTER TABLE category
    ADD INDEX idx_type_sort (type, sort);

-- ==========================================
-- 4. dish 表索引
-- ==========================================
-- 分类ID外键索引（按分类查询菜品）
ALTER TABLE dish
    ADD INDEX idx_category_id (category_id);

-- 状态索引（查询在售菜品）
ALTER TABLE dish
    ADD INDEX idx_status (status);

-- 组合索引：分类+状态+排序（最常用的查询场景）
ALTER TABLE dish
    ADD INDEX idx_category_status_sort (category_id, status, sort);

-- 逻辑删除标记
ALTER TABLE dish
    ADD INDEX idx_is_deleted (is_deleted);

-- ==========================================
-- 5. dish_flavor 表索引
-- ==========================================
-- 菜品ID外键索引（查询某个菜品的所有口味）
ALTER TABLE dish_flavor
    ADD INDEX idx_dish_id (dish_id);

-- 逻辑删除标记
ALTER TABLE dish_flavor
    ADD INDEX idx_is_deleted (is_deleted);

-- ==========================================
-- 6. employee 表索引
-- ==========================================
-- 状态索引（查询在职员工）
ALTER TABLE employee
    ADD INDEX idx_status (status);

-- 手机号索引（可能用于查询）
ALTER TABLE employee
    ADD INDEX idx_phone (phone);

-- ==========================================
-- 7. orders 表索引
-- ==========================================
-- 用户ID外键索引（查询用户订单）
ALTER TABLE orders
    ADD INDEX idx_user_id (user_id);

-- 地址簿ID外键索引
ALTER TABLE orders
    ADD INDEX idx_address_book_id (address_book_id);

-- 订单号索引（订单查询）
ALTER TABLE orders
    ADD INDEX idx_number (number);

-- 状态索引（按状态筛选订单）
ALTER TABLE orders
    ADD INDEX idx_status (status);

-- 下单时间索引（时间范围查询、排序）
ALTER TABLE orders
    ADD INDEX idx_order_time (order_time);

-- 组合索引：用户+状态+时间（查询用户的某状态订单并按时间排序）
ALTER TABLE orders
    ADD INDEX idx_user_status_time (user_id, status, order_time);

-- 组合索引：状态+时间（管理端按状态查询订单）
ALTER TABLE orders
    ADD INDEX idx_status_time (status, order_time);

-- ==========================================
-- 8. order_detail 表索引
-- ==========================================
-- 订单ID外键索引（查询订单明细）
ALTER TABLE order_detail
    ADD INDEX idx_order_id (order_id);

-- 菜品ID外键索引
ALTER TABLE order_detail
    ADD INDEX idx_dish_id (dish_id);

-- 套餐ID外键索引
ALTER TABLE order_detail
    ADD INDEX idx_setmeal_id (setmeal_id);

-- ==========================================
-- 9. setmeal 表索引
-- ==========================================
-- 分类ID外键索引
ALTER TABLE setmeal
    ADD INDEX idx_category_id (category_id);

-- 状态索引（查询启用的套餐）
ALTER TABLE setmeal
    ADD INDEX idx_status (status);

-- 组合索引：分类+状态（查询某分类下启用的套餐）
ALTER TABLE setmeal
    ADD INDEX idx_category_status (category_id, status);

-- 逻辑删除标记
ALTER TABLE setmeal
    ADD INDEX idx_is_deleted (is_deleted);

-- ==========================================
-- 10. setmeal_dish 表索引
-- ==========================================
-- 套餐ID外键索引（查询套餐包含的菜品）
ALTER TABLE setmeal_dish
    ADD INDEX idx_setmeal_id (setmeal_id);

-- 菜品ID外键索引
ALTER TABLE setmeal_dish
    ADD INDEX idx_dish_id (dish_id);

-- 逻辑删除标记
ALTER TABLE setmeal_dish
    ADD INDEX idx_is_deleted (is_deleted);

-- 排序索引
ALTER TABLE setmeal_dish
    ADD INDEX idx_sort (sort);

-- ==========================================
-- 11. shopping_cart 表索引
-- ==========================================
-- 用户ID外键索引（查询用户购物车）
ALTER TABLE shopping_cart
    ADD INDEX idx_user_id (user_id);

-- 菜品ID外键索引
ALTER TABLE shopping_cart
    ADD INDEX idx_dish_id (dish_id);

-- 套餐ID外键索引
ALTER TABLE shopping_cart
    ADD INDEX idx_setmeal_id (setmeal_id);

-- 创建时间索引（可能用于清理过期购物车数据）
ALTER TABLE shopping_cart
    ADD INDEX idx_create_time (create_time);

-- 组合索引：用户+菜品（检查购物车中是否已存在该菜品）
ALTER TABLE shopping_cart
    ADD INDEX idx_user_dish (user_id, dish_id);

-- 组合索引：用户+套餐（检查购物车中是否已存在该套餐）
ALTER TABLE shopping_cart
    ADD INDEX idx_user_setmeal (user_id, setmeal_id);

-- ==========================================
-- 索引创建完成
-- ==========================================

-- 查看所有表的索引
SELECT TABLE_NAME,
       INDEX_NAME,
       GROUP_CONCAT(COLUMN_NAME ORDER BY SEQ_IN_INDEX) AS COLUMNS,
       INDEX_TYPE,
       NON_UNIQUE
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'luruoyang_delivery'
GROUP BY TABLE_NAME, INDEX_NAME, INDEX_TYPE, NON_UNIQUE
ORDER BY TABLE_NAME, INDEX_NAME;

delete
from users
where 1 = 1;
INSERT INTO users
VALUES ('1494347124635119618', '张三', '15225896256', '男', '371203194801011272', 'avatar_77.jpg', 1),
       ('1494347124635119619', '李四', '15225336925', '男', '371203194801010771', 'avatar_78.jpg', 1),
       ('1494347124635119620', '王五', '18814325399', '男', '371203194801012611', 'avatar_79.jpg', 1),
       ('1494347124635119621', '赵六', '13829090000', '男', '371203194801010616', 'avatar_78.jpg', 1),
       ('1494347124635119622', '赵云', '15637843253', '男', '371203194801012531', 'avatar_80.jpg', 1);