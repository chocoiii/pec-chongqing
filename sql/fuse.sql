DROP TABLE IF EXISTS `fuse`;
CREATE TABLE `fuse`
(
    `task_id`             VARCHAR(100) NOT NULL,
    `file_name`           TEXT,
    `simulate_network`    INT,
    `electrical_distance` FLOAT,
    `create_time`         DATETIME,
    `status`              INT,
    PRIMARY KEY (`task_id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

INSERT INTO `fuse` VALUES ('111', '车网融合仿真测试1', 1, 0.1, '2022-10-17 12:02:33', 0);
INSERT INTO `fuse` VALUES ('222', '车网融合仿真测试2', 1, 0.2, '2022-10-17 10:12:14', 0);
INSERT INTO `fuse` VALUES ('333', '车网融合仿真测试3', 2, 0.1, '2022-10-16 08:13:56', 0);
INSERT INTO `fuse` VALUES ('444', '车网融合仿真测试4', 2, 0.2, '2022-10-11 16:02:45', 0);
INSERT INTO `fuse` VALUES ('555', '车网融合仿真测试5', 3, 0.1, '2022-10-11 10:34:21', 0);
INSERT INTO `fuse` VALUES ('666', '车网融合仿真测试6', 3, 0.2, '2022-10-09 20:23:41', 0);