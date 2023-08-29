DROP TABLE IF EXISTS `station_health`;
CREATE TABLE `station_health`
(
    `id`               BIGINT NOT NULL AUTO_INCREMENT,
    `QY`               VARCHAR(20),
    `CZ`               TEXT,
    `ZZS`              INT,
    `JKZS`             INT,
    `YJKZS`            INT,
    `GZZS`             INT,
    `CZJKD`            INT,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

INSERT INTO `station_health` VALUES (1, '九龙坡区', '金凤镇人民政府充电站', 2, 2, 0, 0, 92);
INSERT INTO `station_health` VALUES (2, '巴南区', '巴南看守所充电站)', 8, 6, 2, 0, 89);
INSERT INTO `station_health` VALUES (3, '渝北区', '空港公交充电站（内部）', 8, 7, 1, 0, 90);
INSERT INTO `station_health` VALUES (4, '合川区', '瑞山路供电公司充电站', 3, 3, 0, 0, 93);
INSERT INTO `station_health` VALUES (5, '武隆区', '巷口镇融荣房地产公司充电站', 3, 3, 0, 0, 92);
INSERT INTO `station_health` VALUES (6, '南川区', '戴斯大酒店充电站', 2, 1, 1, 0, 92);
INSERT INTO `station_health` VALUES (7, '武隆区', '罗州坝广场充电站', 2, 2, 0, 0, 94);
INSERT INTO `station_health` VALUES (8, '九龙坡区', '巴福镇政府充电站', 4, 4, 0, 0, 92);
INSERT INTO `station_health` VALUES (9, '合川区', '南溪工业园区充电站', 3, 3, 0, 0, 93);
INSERT INTO `station_health` VALUES (10, '江津区', '恒大金碧天下大酒店充电站', 2, 2, 0, 0, 93);
