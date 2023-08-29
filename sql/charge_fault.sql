DROP TABLE IF EXISTS `charge_fault`;
CREATE TABLE `charge_fault`
(
    `id`               BIGINT NOT NULL AUTO_INCREMENT,
    `ZT`               VARCHAR(20),
    `CZ`               TEXT,
    `CDZ`              VARCHAR(100),
    `CDKSSJ`           DATETIME,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB  DEFAULT CHARSET=utf8;

INSERT INTO `charge_fault` VALUES (1, '空闲', '南京市江宁区国家电网充电站', '1号充电桩', '2022-08-26 17:25:07');
INSERT INTO `charge_fault` VALUES (2, '空闲', '南京市江宁区国家电网充电站', '2号充电桩', '2022-08-13 15:05:36');
INSERT INTO `charge_fault` VALUES (3, '空闲', '南京市江宁区江苏鲸充充电站', '3号充电桩', '2022-08-03 09:25:32');
INSERT INTO `charge_fault` VALUES (4, '空闲', '南京市江宁区江苏鲸充充电站', '2号充电桩', '2022-07-29 06:28:59');
INSERT INTO `charge_fault` VALUES (5, '空闲', '南京市建邺区星星充电充电站', '1号充电桩', '2022-07-22 07:26:39');
INSERT INTO `charge_fault` VALUES (6, '空闲', '南京市建邺区星星充电充电站', '2号充电桩', '2022-07-12 15:36:40');
INSERT INTO `charge_fault` VALUES (7, '空闲', '南京市秦淮区万马爱充充电站', '4号充电桩', '2022-07-07 14:29:30');
INSERT INTO `charge_fault` VALUES (8, '空闲', '南京市秦淮区万马爱充充电站', '2号充电桩', '2022-06-26 11:35:36');
INSERT INTO `charge_fault` VALUES (9, '空闲', '南京市秦淮区江苏鲸充充电站(必得大厦)', '1号充电桩', '2022-06-16 09:08:57');
INSERT INTO `charge_fault` VALUES (10, '空闲', '南京市秦淮区江苏鲸充充电站(必得大厦)', '3号充电桩', '2022-06-05 10:12:39');
INSERT INTO `charge_fault` VALUES (11, '空闲', '南京市秦淮区夫子庙站', '2号充电桩', '2022-05-25 23:25:08');
INSERT INTO `charge_fault` VALUES (12, '空闲', '南京市江宁区南京能瑞充电站', '2号充电桩', '2022-05-24 08:19:26');
INSERT INTO `charge_fault` VALUES (13, '空闲', '南京市秦淮区特来电充电站', '3号充电桩', '2022-05-24 13:15:09');
INSERT INTO `charge_fault` VALUES (14, '空闲', '南京市雨花台区南京能瑞充电站', '2号充电桩', '2022-05-23 12:59:30');
INSERT INTO `charge_fault` VALUES (15, '空闲', '南京市溧水区比亚迪汽车充电站', '4号充电桩', '2022-05-23 12:56:14');