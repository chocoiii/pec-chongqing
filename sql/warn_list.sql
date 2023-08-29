DROP TABLE IF EXISTS `warn_list`;
CREATE TABLE `warn_list`
(
    `id`               BIGINT NOT NULL AUTO_INCREMENT,
    `CDZ`              VARCHAR(100),
    `CZ`               TEXT,
    `YJSJ`             DATETIME,
    `YHDM`             INT,
    `YHMS`             TEXT,
    `ZT`               VARCHAR(30),
    PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

INSERT INTO `warn_list` VALUES (1, '2号充电桩', '渝北区空港公交充电站（内部）', '2022-08-24 06:08:46', 20008, '直流接触器吸合故障', '已处理');
INSERT INTO `warn_list` VALUES (2, '7号充电桩', '合川区瑞山路供电公司充电站', '2022-08-11 16:48:59', 20014, '直流接触器老化', '待处理');
INSERT INTO `warn_list` VALUES (3, '14号充电桩', '九龙坡区金凤镇人民政府充电站', '2022-08-05 18:45:54', 20011, '辅源供电电压欠压', '已处理');
INSERT INTO `warn_list` VALUES (4, '8号充电桩', '合川区瑞山路供电公司充电站', '2022-07-27 14:26:29', 20012, '电源稳定度差', '待处理');
INSERT INTO `warn_list` VALUES (5, '2号充电桩', '南川区戴斯大酒店充电站', '2022-07-13 13:16:18', 20008, '直流接触器吸合故障', '已处理');
INSERT INTO `warn_list` VALUES (6, '3号充电桩', '武隆区巷口镇融荣房地产公司充电站', '2022-07-07 12:38:10', 20014, '直流接触器老化', '已处理');
INSERT INTO `warn_list` VALUES (7, '1号充电桩', '江津区恒大金碧天下大酒店充电站', '2022-06-24 08:49:51', 20011, '辅源供电电压欠压', '已处理');
INSERT INTO `warn_list` VALUES (8, '2号充电桩', '合川区南溪工业园区充电站', '2022-06-15 05:19:20', 20012, '电源稳定度差', '已处理');
INSERT INTO `warn_list` VALUES (9, '4号充电桩', '武隆区罗州坝广场充电站', '2022-06-04 11:56:23', 20008, '直流接触器吸合故障', '已处理');
INSERT INTO `warn_list` VALUES (10, '3号充电桩', '南川区戴斯大酒店充电站', '2022-06-03 10:15:29', 20014, '直流接触器老化', '已处理');
INSERT INTO `warn_list` VALUES (11, '2号充电桩', '江津区恒大金碧天下大酒店充电站', '2022-06-02 09:18:16', 20011, '辅源供电电压欠压', '已处理');
INSERT INTO `warn_list` VALUES (12, '3号充电桩', '九龙坡区巴福镇政府充电站', '2022-06-01 12:15:13', 20012, '电源稳定度差', '已处理');