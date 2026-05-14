-- 创建通知表（如果不存在）
CREATE TABLE IF NOT EXISTS notification (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL COMMENT '通知标题',
    content TEXT NOT NULL COMMENT '通知内容',
    type VARCHAR(50) DEFAULT '教学通知' COMMENT '通知类型',
    publisher VARCHAR(50) NOT NULL COMMENT '发布人',
    publish_time DATETIME NOT NULL COMMENT '发布时间',
    is_important INT DEFAULT 0 COMMENT '是否重要：0-普通，1-重要',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知公告表';

-- 插入示例数据（使用INSERT IGNORE避免重复插入）
INSERT IGNORE INTO notification (id, title, content, type, publisher, publish_time, is_important) VALUES
(1, '期末考试安排通知', '2024年春季学期期末考试将于6月20日开始，请各位老师和同学做好准备。', '教学通知', '教务处', '2024-05-15 09:30:00', 1),
(2, '五一劳动节放假通知', '根据国家规定，五一劳动节放假时间为5月1日至5月5日，共5天。', '活动通知', '教务处', '2024-04-28 14:20:00', 0),
(3, '系统维护通知', '系统将于本周六凌晨2:00-6:00进行升级维护，请提前做好数据备份。', '系统通知', '信息中心', '2024-05-13 16:45:00', 0);
