-- =====================================================
-- V1: 创建股票相关表（指数、股票、板块）
-- =====================================================

-- 指数基本信息表（维度表）
CREATE TABLE IF NOT EXISTS `stock_index_info` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `stock_index_code` VARCHAR(20) NOT NULL COMMENT '指数代码（如：000001）',
    `stock_index_name` VARCHAR(50) NOT NULL COMMENT '指数名称（如：上证指数）',
    `index_type` VARCHAR(20) NOT NULL COMMENT '指数类型：SH-沪市，SZ-深市，CSI-中证，OTHER-其他',
    `base_point` DECIMAL(12,4) DEFAULT 1000 COMMENT '基期点数',
    `base_date` DATE COMMENT '基期日期',
    `publish_date` DATE COMMENT '发布日期',
    `calculation_type` VARCHAR(20) COMMENT '计算方式：市值加权/价格加权/等权重',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用，1-启用',
    `sort_order` SMALLINT DEFAULT 0 COMMENT '排序顺序',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_stock_index_code` (`stock_index_code`),
    KEY `idx_stock_index_name` (`stock_index_name`),
    KEY `idx_type_status` (`index_type`, `status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='指数信息表';

-- 指数实时行情表（事实表）
CREATE TABLE IF NOT EXISTS `index_quote` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `index_code` VARCHAR(20) NOT NULL COMMENT '指数代码',
    `current_point` DECIMAL(12,4) NOT NULL COMMENT '当前最新点数',
    `change_point` DECIMAL(12,4) NOT NULL COMMENT '涨跌额（点数变化）',
    `change_percent` DECIMAL(10,4) NOT NULL COMMENT '涨跌幅（百分比）',
    `turnover` DECIMAL(18,2) NOT NULL DEFAULT 0.00 COMMENT '成交金额（亿元）',
    `open_point` DECIMAL(12,4) COMMENT '今开点数',
    `high_point` DECIMAL(12,4) COMMENT '最高点数',
    `low_point` DECIMAL(12,4) COMMENT '最低点数',
    `previous_close` DECIMAL(12,4) COMMENT '昨日收盘',
    `volume` BIGINT COMMENT '成交量（手）',
    `amplitude` DECIMAL(10,4) COMMENT '振幅（%）',
    `quote_time` DATETIME NOT NULL COMMENT '行情时间',
    `trade_date` DATE GENERATED ALWAYS AS (DATE(quote_time)) STORED COMMENT '交易日期（生成列）',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_index_quote` (`index_code`, `quote_time`),
    KEY `idx_index_code` (`index_code`),
    KEY `idx_quote_time` (`quote_time`),
    KEY `idx_trade_date` (`trade_date`),
    KEY `idx_change_percent` (`change_percent`),
    FOREIGN KEY (`index_code`) REFERENCES `index_info` (`index_code`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='指数实时行情表'
PARTITION BY RANGE (YEAR(quote_time)) (
    PARTITION p2023 VALUES LESS THAN (2024),
    PARTITION p2024 VALUES LESS THAN (2025),
    PARTITION p2025 VALUES LESS THAN (2026),
    PARTITION p2026 VALUES LESS THAN (2027),
    PARTITION p_future VALUES LESS THAN MAXVALUE
);

-- 股票基本信息表
CREATE TABLE IF NOT EXISTS `stock_info` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `stock_code` VARCHAR(10) NOT NULL COMMENT '股票代码（如：600036）',
    `stock_name` VARCHAR(50) NOT NULL COMMENT '股票名称（如：招商银行）',
    `market_type` VARCHAR(10) NOT NULL COMMENT '市场类型：SH-沪市，SZ-深市，BJ-北交所',
    `sector_code` VARCHAR(20) COMMENT '所属板块代码',
    `industry` VARCHAR(50) COMMENT '所属行业',
    `concept` VARCHAR(200) COMMENT '概念板块（多个用逗号分隔）',
    `listing_date` DATE COMMENT '上市日期',
    `total_shares` BIGINT COMMENT '总股本（股）',
    `circulating_shares` BIGINT COMMENT '流通股本（股）',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停牌/退市，1-正常交易',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_stock_code` (`stock_code`),
    KEY `idx_stock_name` (`stock_name`),
    KEY `idx_sector_code` (`sector_code`),
    KEY `idx_industry` (`industry`),
    KEY `idx_market_type` (`market_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='股票基本信息表';

-- 股票实时行情表
CREATE TABLE IF NOT EXISTS `stock_quote` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `stock_code` VARCHAR(10) NOT NULL COMMENT '股票代码',
    `current_price` DECIMAL(10,3) NOT NULL COMMENT '当前价格',
    `change_price` DECIMAL(10,3) NOT NULL COMMENT '涨跌额',
    `change_percent` DECIMAL(10,4) NOT NULL COMMENT '涨跌幅（%）',
    `open_price` DECIMAL(10,3) COMMENT '今开价格',
    `close_price` DECIMAL(10,3) COMMENT '昨日收盘',
    `high_price` DECIMAL(10,3) COMMENT '最高价',
    `low_price` DECIMAL(10,3) COMMENT '最低价',
    `volume` BIGINT COMMENT '成交量（手）',
    `turnover` DECIMAL(18,2) COMMENT '成交金额（元）',
    `turnover_rate` DECIMAL(10,4) COMMENT '换手率（%）',
    `pe_ratio` DECIMAL(12,4) COMMENT '市盈率',
    `pb_ratio` DECIMAL(12,4) COMMENT '市净率',
    `amplitude` DECIMAL(10,4) COMMENT '振幅（%）',
    `quote_time` DATETIME NOT NULL COMMENT '行情时间',
    `trade_date` DATE GENERATED ALWAYS AS (DATE(quote_time)) STORED COMMENT '交易日期',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_stock_quote` (`stock_code`, `quote_time`),
    KEY `idx_stock_code` (`stock_code`),
    KEY `idx_quote_time` (`quote_time`),
    KEY `idx_change_percent` (`change_percent`),
    KEY `idx_turnover` (`turnover`),
    KEY `idx_trade_date` (`trade_date`),
    FOREIGN KEY (`stock_code`) REFERENCES `stock_info` (`stock_code`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='股票实时行情表'
PARTITION BY RANGE (YEAR(quote_time)) (
    PARTITION p2023 VALUES LESS THAN (2024),
    PARTITION p2024 VALUES LESS THAN (2025),
    PARTITION p2025 VALUES LESS THAN (2026),
    PARTITION p_future VALUES LESS THAN MAXVALUE
);

-- 股票热榜排行表
CREATE TABLE IF NOT EXISTS `stock_ranking` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `stock_code` VARCHAR(10) NOT NULL COMMENT '股票代码',
    `rank_type` VARCHAR(20) NOT NULL COMMENT '排行类型：GAIN-涨幅榜，TURNOVER-成交榜，ACTIVE-活跃榜，STRONG-强势榜',
    `rank_order` INT NOT NULL COMMENT '排名顺序（1-100）',
    `change_percent` DECIMAL(10,4) NOT NULL COMMENT '涨跌幅（%）',
    `current_price` DECIMAL(10,3) NOT NULL COMMENT '当前价格',
    `turnover` DECIMAL(18,2) COMMENT '成交金额',
    `turnover_rate` DECIMAL(10,4) COMMENT '换手率',
    `limit_up_times` INT DEFAULT 0 COMMENT '涨停次数（用于连板榜）',
    `quote_time` DATETIME NOT NULL COMMENT '行情时间',
    `rank_date` DATE GENERATED ALWAYS AS (DATE(quote_time)) STORED COMMENT '排名日期',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_rank` (`rank_type`, `rank_order`, `quote_time`),
    KEY `idx_stock_code` (`stock_code`),
    KEY `idx_rank_type` (`rank_type`),
    KEY `idx_rank_order` (`rank_order`),
    KEY `idx_quote_time` (`quote_time`),
    KEY `idx_rank_date` (`rank_date`),
    KEY `idx_type_time_order` (`rank_type`, `quote_time`, `rank_order`),
    FOREIGN KEY (`stock_code`) REFERENCES `stock_info` (`stock_code`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='股票热榜排行表';

-- 板块基本信息表
CREATE TABLE IF NOT EXISTS `sector_info` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `sector_code` VARCHAR(20) NOT NULL COMMENT '板块代码',
    `sector_name` VARCHAR(50) NOT NULL COMMENT '板块名称',
    `sector_type` VARCHAR(20) NOT NULL COMMENT '板块类型：INDUSTRY-行业板块，CONCEPT-概念板块，REGION-地区板块',
    `parent_code` VARCHAR(20) COMMENT '父级板块代码',
    `stock_count` INT DEFAULT 0 COMMENT '成分股数量',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用，1-启用',
    `sort_order` INT DEFAULT 0 COMMENT '排序',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_sector_code` (`sector_code`),
    KEY `idx_sector_name` (`sector_name`),
    KEY `idx_sector_type` (`sector_type`),
    KEY `idx_parent_code` (`parent_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='板块基本信息表';

-- 板块实时行情表
CREATE TABLE IF NOT EXISTS `sector_quote` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `sector_code` VARCHAR(20) NOT NULL COMMENT '板块代码',
    `sector_name` VARCHAR(50) NOT NULL COMMENT '板块名称',
    `current_point` DECIMAL(12,4) COMMENT '板块指数',
    `change_percent` DECIMAL(10,4) NOT NULL COMMENT '涨跌幅（%）',
    `change_point` DECIMAL(12,4) COMMENT '涨跌点数',
    `advance_stocks` INT DEFAULT 0 COMMENT '上涨家数',
    `decline_stocks` INT DEFAULT 0 COMMENT '下跌家数',
    `limit_up_stocks` INT DEFAULT 0 COMMENT '涨停家数',
    `limit_down_stocks` INT DEFAULT 0 COMMENT '跌停家数',
    `turnover` DECIMAL(18,2) NOT NULL DEFAULT 0.00 COMMENT '板块成交额（元）',
    `leader_stock` VARCHAR(10) COMMENT '领涨股票代码',
    `leader_stock_name` VARCHAR(50) COMMENT '领涨股票名称',
    `leader_change_percent` DECIMAL(10,4) COMMENT '领涨股票涨幅',
    `quote_time` DATETIME NOT NULL COMMENT '行情时间',
    `trade_date` DATE GENERATED ALWAYS AS (DATE(quote_time)) STORED COMMENT '交易日期',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_sector_quote` (`sector_code`, `quote_time`),
    KEY `idx_sector_code` (`sector_code`),
    KEY `idx_change_percent` (`change_percent`),
    KEY `idx_turnover` (`turnover`),
    KEY `idx_quote_time` (`quote_time`),
    KEY `idx_trade_date` (`trade_date`),
    KEY `idx_sector_leader` (`leader_stock`),
    FOREIGN KEY (`sector_code`) REFERENCES `sector_info` (`sector_code`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='板块实时行情表'
PARTITION BY RANGE (YEAR(quote_time)) (
    PARTITION p2023 VALUES LESS THAN (2024),
    PARTITION p2024 VALUES LESS THAN (2025),
    PARTITION p_future VALUES LESS THAN MAXVALUE
);

-- =====================================================
-- 初始化基础数据
-- =====================================================

-- 插入基础指数数据
INSERT INTO `index_info` (`index_code`, `index_name`, `index_type`, `sort_order`) VALUES
('000001', '上证指数', 'SH', 1),
('399001', '深证成指', 'SZ', 2),
('399006', '创业板指', 'SZ', 3),
('000688', '科创50', 'SH', 4),
('899050', '北证50', 'OTHER', 5),
('000689', '科创综指', 'SH', 6),
('000903', '中证A500', 'CSI', 7),
('000300', '沪深300', 'CSI', 8),
('000852', '中证1000', 'CSI', 9),
('000016', '上证50', 'SH', 10),
('399330', '深证100', 'SZ', 11);

-- 插入示例板块数据
INSERT INTO `sector_info` (`sector_code`, `sector_name`, `sector_type`) VALUES
('BK0438', '半导体', 'INDUSTRY'),
('BK0450', '新能源汽车', 'CONCEPT'),
('BK0475', '人工智能', 'CONCEPT'),
('BK0445', '医药生物', 'INDUSTRY'),
('BK0455', '券商概念', 'CONCEPT');

-- =====================================================
-- 视图定义
-- =====================================================

-- 查询最新指数行情
CREATE OR REPLACE VIEW v_latest_index_quote AS
SELECT
    i.index_name,
    i.index_code,
    q.current_point,
    q.change_point,
    q.change_percent,
    q.turnover,
    DATE_FORMAT(q.quote_time, '%Y-%m-%d %H:%i:%s') as quote_time
FROM index_info i
INNER JOIN index_quote q ON i.index_code = q.index_code
WHERE (q.index_code, q.quote_time) IN (
    SELECT index_code, MAX(quote_time)
    FROM index_quote
    GROUP BY index_code
)
AND i.status = 1
ORDER BY i.sort_order;

-- 查询最新涨幅榜
CREATE OR REPLACE VIEW v_latest_gain_ranking AS
SELECT
    r.rank_order,
    s.stock_code,
    s.stock_name,
    r.current_price,
    r.change_percent,
    r.turnover,
    r.turnover_rate,
    s.industry,
    DATE_FORMAT(r.quote_time, '%Y-%m-%d %H:%i:%s') as quote_time
FROM stock_ranking r
INNER JOIN stock_info s ON r.stock_code = s.stock_code
WHERE r.rank_type = 'GAIN'
AND (r.rank_type, r.quote_time) IN (
    SELECT rank_type, MAX(quote_time)
    FROM stock_ranking
    GROUP BY rank_type
)
ORDER BY r.rank_order ASC
LIMIT 20;

-- 查询最新板块涨幅排行
CREATE OR REPLACE VIEW v_latest_sector_ranking AS
SELECT
    s.sector_code,
    s.sector_name,
    s.sector_type,
    q.change_percent,
    q.turnover,
    q.advance_stocks,
    q.decline_stocks,
    q.limit_up_stocks,
    q.leader_stock_name as leader_stock,
    q.leader_change_percent as leader_change,
    CASE
        WHEN q.change_percent > 0 THEN '红盘'
        WHEN q.change_percent < 0 THEN '绿盘'
        ELSE '平盘'
    END as market_status,
    DATE_FORMAT(q.quote_time, '%Y-%m-%d %H:%i:%s') as quote_time
FROM sector_info s
INNER JOIN sector_quote q ON s.sector_code = q.sector_code
WHERE (q.sector_code, q.quote_time) IN (
    SELECT sector_code, MAX(quote_time)
    FROM sector_quote
    GROUP BY sector_code
)
AND s.status = 1
ORDER BY q.change_percent DESC;
