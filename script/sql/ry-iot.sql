
DROP DATABASE IF EXISTS `ry-iot`;
CREATE DATABASE `ry-iot` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ry-iot`;

/******************************************/
/*   载具型号表   */
/******************************************/
CREATE TABLE iot_model (
    id                  BIGINT          NOT NULL        COMMENT '主键',
    tenant_id           VARCHAR(20)             COMMENT '租户编号',
    model_name          VARCHAR(50)     NOT NULL        COMMENT '载具型号',
    model_desc          VARCHAR(200)                    COMMENT '载具型号描述',
    model_type          VARCHAR(50)     NOT NULL        COMMENT '载具类型',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者',
    status              char(1)       default '0'         COMMENT '状态（0正常 1停用）',
    PRIMARY KEY (id)
) engine=innodb comment = '载具型号表';

/******************************************/
/*   载具信息表   */
/******************************************/
CREATE TABLE iot_vehicle (
    id                  BIGINT          NOT NULL        COMMENT '主键',
    tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
    mmsi                BIGINT          UNIQUE NOT NULL        COMMENT '载具唯一识别码',
    remark              VARCHAR(200)                    COMMENT '备注',
    model_id            BIGINT          NOT NULL        COMMENT '载具型号',
    production_time     DATETIME                        COMMENT '生产日期',
    latest_lng          DECIMAL(11,7)                   COMMENT '最新经度',
    latest_lat          DECIMAL(10,7)                   COMMENT '最新纬度',
    latest_update       BIGINT                          COMMENT '最新坐标更新时间',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    status              char(1)         default '0'     COMMENT '状态（0正常 1停用）',
    on_line             char(1)         default '1'     COMMENT '在线状态 (0在线 1下线)',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者',
    PRIMARY KEY (id)
) engine=innodb comment = '载具信息表';

-- 创建设备坐标历史记录表
CREATE TABLE iot_vehicle_location (
   location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
   tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
   vehicle_id          BIGINT                  NOT NULL    COMMENT '载具ID，关联iot_vehicle表MMSI',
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

/******************************************/
/*   网桥权限校验表   */
/******************************************/
CREATE TABLE iot_broker (
    id                  BIGINT          PRIMARY KEY             COMMENT '主键',
    tenant_id           varchar(20)     NOT NULL                COMMENT '租户编号',
    mmsi                BIGINT          UNIQUE NOT NULL         COMMENT '载具唯一识别码（客户端id）',
    api_key             VARCHAR(20)     UNIQUE NOT NULL         COMMENT '客户端用户名',
    secret_key          VARCHAR(20)     NOT NULL        COMMENT '客户端密钥',
    status              char(1)         default '0'     COMMENT '状态（0正常 1停用）',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    valid_time_start    DATETIME                        COMMENT '有效期开始时间',
    valid_time_end      DATETIME                        COMMENT '有效期结束时间',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者'
) engine=innodb comment = '网桥权限校验表';
insert into iot_broker values(0, '000000', 999000999, 'admin', 'public',  0, null, null, null, null, 103, 1, 1);


/******************************************/
/*   网桥权限校验日志表   */
/******************************************/
CREATE TABLE iot_broker_log(
    id                      BIGINT                                  COMMENT '主键',
    tenant_id               VARCHAR(20)     default '000000'        COMMENT '租户编号',
    client_id               VARCHAR(64)     NOT NULL                COMMENT '客户端ID',
    username                VARCHAR(64)     NOT NULL                COMMENT '消息目的用户名',
    peer_name               VARCHAR(64)     NOT NULL                COMMENT '客户端的 IPAddress 和 Port',
    log_time                datetime                                COMMENT '操作时间',
    cost_time               VARCHAR(20)     NOT NULL                COMMENT '完成时间',
    event_type              char(1)         default '0'             COMMENT '事件类型',
    event_desc              VARCHAR(30)                             COMMENT '事件描述',
    create_dept       bigint(20)      default null               comment '创建部门',
    create_by         bigint(20)      default null               comment '创建者',
    create_time       datetime                                   comment '创建时间',
    update_by         bigint(20)      default null               comment '更新者',
    update_time       datetime                                   comment '更新时间',
    PRIMARY KEY (id)
) engine=innodb comment = '网桥权限校验日志表';
