-- =====================================================
-- V2: 创建新闻事件表
-- =====================================================

CREATE TABLE `news_event` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `source` VARCHAR(100) DEFAULT NULL COMMENT '信息来源',
    `title` VARCHAR(500) NOT NULL COMMENT '新闻标题',
    `subject` VARCHAR(200) DEFAULT NULL COMMENT '事件主体',
    `event` VARCHAR(500) DEFAULT NULL COMMENT '事件',
    `event_created_at` DATETIME DEFAULT NULL COMMENT '事件发生时间',
    `duration` VARCHAR(50) DEFAULT NULL COMMENT '事件持续时间',
    `scale` VARCHAR(100) DEFAULT NULL COMMENT '影响范围',
    `reason` TEXT DEFAULT NULL COMMENT '原因',
    `effect` TEXT DEFAULT NULL COMMENT '影响路径',
    `news_attr` ENUM('利好', '利空', '无属性') DEFAULT '无属性' COMMENT '新闻属性',
    `web_url` VARCHAR(500) DEFAULT NULL COMMENT '新闻链接',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_title` (`title`(191)),
    KEY `idx_subject` (`subject`),
    KEY `idx_event_created_at` (`event_created_at`),
    KEY `idx_news_attr` (`news_attr`),
    KEY `idx_source` (`source`),
    FULLTEXT KEY `ft_title_event` (`title`, `event`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='新闻事件表';
