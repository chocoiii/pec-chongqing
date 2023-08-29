DROP TABLE IF EXISTS `knowledge_audit`;
CREATE TABLE `knowledge_audit`
(
    `id`               BIGINT NOT NULL AUTO_INCREMENT,
    `knowledge_type`   VARCHAR(30),
    `severity_level`   VARCHAR(20),
    `description`      TEXT,
    `entry_time`       DATETIME,
    `entry_person`     VARCHAR(20),
    `status`           VARCHAR(20),
    `audit_time`       DATETIME,
    `audit_person`     VARCHAR(20),
    PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

INSERT INTO `knowledge_audit` VALUES (1, '电气元件', '一般故障', '交流输入断路器跳闸故障', '2022-08-26 17:25:07', '李工', '通过', '2022-10-11 08:25:03', '张经理');
INSERT INTO `knowledge_audit` VALUES (2, '电气元件', '告警', '避雷器动作报警', '2022-09-21 17:19:27', '吴工', '通过', '2022-10-11 08:25:03', '张经理');
INSERT INTO `knowledge_audit` VALUES (3, '充电模块', '提示', '充电模块过温故障', '2023-01-22 10:21:07', '李工', '通过', '2023-01-24 11:21:33', '朱经理');
INSERT INTO `knowledge_audit` VALUES (4, '充电模块', '紧急故障', '充电模块输出短路故障', '2023-01-26 14:31:07', '张工', '通过', '2023-01-28 16:44:13', '龙经理');
INSERT INTO `knowledge_audit` VALUES (5, '电气元件', '一般故障', '辅助电源输出故障', '2023-02-01 09:31:28', '吴工', '通过', '2023-02-03 17:22:53', '张经理');
INSERT INTO `knowledge_audit` VALUES (6, '内部环境', '轻微故障', '充电桩过温故障', '2023-02-04 19:41:21', '张工', '通过', '2023-02-08 18:21:53', '龙经理');
INSERT INTO `knowledge_audit` VALUES (7, '内部环境', '紧急故障', '烟感报警', '2023-02-05 13:52:21', '李工', '通过', '2023-02-07 18:23:13', '朱经理');
INSERT INTO `knowledge_audit` VALUES (8, '内部环境', '提示', '环境湿度报警', '2023-02-05 19:12:21', '张工', '通过', '2023-02-07 19:23:13', '朱经理');
INSERT INTO `knowledge_audit` VALUES (9, '充电模块', '一般故障', 'A开关模块故障', '2023-02-11 20:12:21', '吴工', '通过', '2023-02-12 10:44:02', '张经理');
INSERT INTO `knowledge_audit` VALUES (10, '逻辑类', '轻微故障', '充电控制器“版本校验”未完成', '2023-02-12 15:52:21', '李工', '通过', '2023-02-14 10:44:02', '张经理');
INSERT INTO `knowledge_audit` VALUES (11, '电气元件', '一般故障', '直流输出熔断器动作告警', '2023-02-15 07:43:21', '吴工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (12, '逻辑类', '一般故障', '电能计量异常故障', '2023-02-17 14:31:31', '吴工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (13, '逻辑类', '轻微故障', '车辆鉴权码不一致', '2023-02-22 15:52:21', '张工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (14, '通讯类', '轻微故障', '充电控制器通讯超时', '2023-02-23 09:53:33', '张工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (15, '通讯类', '轻微故障', '充电停止命令应答超时', '2023-02-26 17:47:51', '李工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (16, '车桩交互', '轻微故障', 'BCP充电参数配置报文超时', '2023-03-01 15:52:21', '张工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (17, '车桩交互', '严重故障', 'BSM报文中单体动力蓄电池电压过高', '2023-03-07 14:32:38', '吴工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (18, '车桩交互', '严重故障', 'BRO准备就绪后取消', '2023-03-12 16:24:24', '李工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (19, '充电模块', '紧急故障', '充电模块地址异常故障，地址越界或冲突', '2023-03-16 12:02:00', '李工', '未通过', NULL, NULL);
INSERT INTO `knowledge_audit` VALUES (20, '车桩交互', '轻微故障', 'BST检测点2电压检测故障', '2023-03-19 07:52:21', '李工', '未通过', NULL, NULL);