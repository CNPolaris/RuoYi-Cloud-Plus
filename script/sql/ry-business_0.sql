/******************************************/
/*   分库分表设计   */
/******************************************/
-- 分库0
DROP DATABASE IF EXISTS `ry-business_0`;
CREATE DATABASE `ry-business_0` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ry-business_0`;
-- 分表0
CREATE TABLE iot_broker_msg_0 (
                                  id                  BIGINT          NOT NULL                COMMENT '主键',
                                  tenant_id           VARCHAR(20)     default '000000'        COMMENT '租户编号',
                                  mmsi                BIGINT                                     COMMENT '识别码',
                                  topic               VARCHAR(256)                            COMMENT '话题',
                                  msg               TEXT                                      COMMENT '消息内容',
                                  timestamp         BIGINT                                  COMMENT '时间戳',
                                  create_dept       bigint(20)      default null               comment '创建部门',
                                  create_by         bigint(20)      default null               comment '创建者',
                                  create_time       datetime                                   comment '创建时间',
                                  update_by         bigint(20)      default null               comment '更新者',
                                  update_time       datetime                                   comment '更新时间',
                                  PRIMARY KEY (id),
-- 普通索引
                                  KEY `idx_mmsi` (`mmsi`)
) engine=innodb comment = '数据中心表0';
-- 分表1
CREATE TABLE iot_broker_msg_1 (
                                  id                BIGINT          NOT NULL                    COMMENT '主键',
                                  tenant_id         VARCHAR(20)     default '000000'            COMMENT '租户编号',
                                  mmsi              BIGINT                                         COMMENT '识别码',
                                  topic             VARCHAR(256)                                COMMENT '话题',
                                  msg               TEXT                                        COMMENT '消息内容',
                                  timestamp         BIGINT                                    COMMENT '时间戳',
                                  create_dept       bigint(20)      default null               comment '创建部门',
                                  create_by         bigint(20)      default null               comment '创建者',
                                  create_time       datetime                                   comment '创建时间',
                                  update_by         bigint(20)      default null               comment '更新者',
                                  update_time       datetime                                   comment '更新时间',
                                  PRIMARY KEY (id),
-- 普通索引
                                  KEY `idx_mmsi` (`mmsi`)
) engine=innodb comment = '数据中心表1';
-- 创建设备坐标历史记录表 0
CREATE TABLE iot_vehicle_location_0 (
                                       location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
                                       tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
                                       vehicle_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_vehicle表',
                                       lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
                                       lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
                                       alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
                                       speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
                                       direction          DECIMAL(5,2) DEFAULT    NULL        COMMENT '方向角（0-360度）',
                                       record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
                                       create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
                                       update_time         DATETIME                        COMMENT '更新时间',
                                       create_dept         bigint(20)                      COMMENT '创建部门',
                                       create_by           bigint(20)                      COMMENT '创建者',
                                       update_by           bigint(20)                      COMMENT '更新者',
                                       PRIMARY KEY (`location_id`),
-- 核心索引：支持按设备查询某段时间的轨迹
                                       KEY `idx_vehicle_time` (`vehicle_id`, `record_time`),
-- 辅助索引：用于按时间范围统计全量设备活动
                                       KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';
-- 创建设备坐标历史记录表 1
CREATE TABLE iot_vehicle_location_1 (
                                       location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
                                       tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
                                       vehicle_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_vehicle表',
                                       lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
                                       lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
                                       alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
                                       speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
                                       direction          DECIMAL(5,2) DEFAULT    NULL        COMMENT '方向角（0-360度）',
                                       record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
                                       create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
                                       update_time         DATETIME                        COMMENT '更新时间',
                                       create_dept         bigint(20)                      COMMENT '创建部门',
                                       create_by           bigint(20)                      COMMENT '创建者',
                                       update_by           bigint(20)                      COMMENT '更新者',
                                       PRIMARY KEY (`location_id`),
    -- 核心索引：支持按设备查询某段时间的轨迹
                                       KEY `idx_vehicle_time` (`vehicle_id`, `record_time`),
    -- 辅助索引：用于按时间范围统计全量设备活动
                                       KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';
