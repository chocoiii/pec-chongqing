DROP TABLE IF EXISTS `inference`;
CREATE TABLE `inference`
(
    `task_id`             VARCHAR(100) NOT NULL,
    `file_name`           TEXT,
    `create_time`         DATETIME,
    `status`              INT,
    PRIMARY KEY (`task_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;