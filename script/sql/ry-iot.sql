
USE `ry-cloud`;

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
    mmsi                VARCHAR(20)     UNIQUE NOT NULL        COMMENT '载具唯一识别码',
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
CREATE TABLE iot_device_location (
   location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
   device_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_device表',
   lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
   lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
   alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
   speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
   direction          DECIMAL(5,1) DEFAULT    NULL        COMMENT '方向角（0-360度）',
   record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
   create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
   update_time         DATETIME                        COMMENT '更新时间',
   create_dept         bigint(20)                      COMMENT '创建部门',
   create_by           bigint(20)                      COMMENT '创建者',
   update_by           bigint(20)                      COMMENT '更新者',
   PRIMARY KEY (`location_id`),
-- 核心索引：支持按设备查询某段时间的轨迹
   KEY `idx_device_time` (`device_id`, `record_time`),
-- 辅助索引：用于按时间范围统计全量设备活动
   KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';

/******************************************/
/*   网桥权限校验表   */
/******************************************/
CREATE TABLE iot_broker (
    id                  BIGINT          PRIMARY KEY          COMMENT '主键',
    tenant_id           varchar(20)     NOT NULL                            COMMENT '租户编号',
    mmsi                VARCHAR(20)     UNIQUE NOT NULL         COMMENT '载具唯一识别码（客户端id）',
    api_key             VARCHAR(20)     UNIQUE NOT NULL         COMMENT '客户端用户名',
    secret_key          VARCHAR(20)     NOT NULL        COMMENT '客户端密钥',
    status              char(1)         default '0'     COMMENT '状态（0正常 1停用）',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    valid_time_start    DATETIME                        COMMENT '有效期开始时间',
    valid_time_end      DATETIME                        COMMENT '有效期结束时间',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者',
    FOREIGN KEY (mmsi) REFERENCES iot_vehicle(mmsi) ON DELETE CASCADE
) engine=innodb comment = '网桥权限校验表';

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
    PRIMARY KEY (id)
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
  PRIMARY KEY (id)
) engine=innodb comment = '数据中心表1';
-- 创建设备坐标历史记录表 0
CREATE TABLE iot_device_location_0 (
     location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
     device_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_device表',
     lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
     lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
     alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
     speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
     direction          DECIMAL(5,1) DEFAULT    NULL        COMMENT '方向角（0-360度）',
     record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
     create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
     update_time         DATETIME                        COMMENT '更新时间',
     create_dept         bigint(20)                      COMMENT '创建部门',
     create_by           bigint(20)                      COMMENT '创建者',
     update_by           bigint(20)                      COMMENT '更新者',
     PRIMARY KEY (`location_id`),
-- 核心索引：支持按设备查询某段时间的轨迹
     KEY `idx_device_time` (`device_id`, `record_time`),
-- 辅助索引：用于按时间范围统计全量设备活动
     KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';
-- 创建设备坐标历史记录表 1
CREATE TABLE iot_device_location_1 (
     location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
     device_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_device表',
     lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
     lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
     alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
     speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
     direction          DECIMAL(5,1) DEFAULT    NULL        COMMENT '方向角（0-360度）',
     record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
     create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
     update_time         DATETIME                        COMMENT '更新时间',
     create_dept         bigint(20)                      COMMENT '创建部门',
     create_by           bigint(20)                      COMMENT '创建者',
     update_by           bigint(20)                      COMMENT '更新者',
     PRIMARY KEY (`location_id`),
    -- 核心索引：支持按设备查询某段时间的轨迹
     KEY `idx_device_time` (`device_id`, `record_time`),
    -- 辅助索引：用于按时间范围统计全量设备活动
     KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';
-- 分库1
CREATE DATABASE `ry-business_1` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;
USE `ry-business_1`;
-- 分表0
CREATE TABLE iot_broker_msg_0 (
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
  PRIMARY KEY (id)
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
  PRIMARY KEY (id)
) engine=innodb comment = '数据中心表1';

-- 普通索引
CREATE INDEX idx_mmsi ON iot_broker_msg_0(mmsi);
CREATE INDEX idx_mmsi ON iot_broker_msg_1(mmsi);
-- 为iot_broker_msg_0创建索引
CREATE INDEX idx_tenant_id ON iot_broker_msg_0(tenant_id);
-- 为iot_broker_msg_1创建索引
CREATE INDEX idx_tenant_id ON iot_broker_msg_1(tenant_id);
-- 创建设备坐标历史记录表
CREATE TABLE iot_device_location_0 (
   location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
   device_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_device表',
   lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
   lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
   alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
   speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
   direction          DECIMAL(5,1) DEFAULT    NULL        COMMENT '方向角（0-360度）',
   record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
   create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
   update_time         DATETIME                        COMMENT '更新时间',
   create_dept         bigint(20)                      COMMENT '创建部门',
   create_by           bigint(20)                      COMMENT '创建者',
   update_by           bigint(20)                      COMMENT '更新者',
   PRIMARY KEY (`location_id`),
-- 核心索引：支持按设备查询某段时间的轨迹
   KEY `idx_device_time` (`device_id`, `record_time`),
-- 辅助索引：用于按时间范围统计全量设备活动
   KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';
-- 创建设备坐标历史记录表
CREATE TABLE iot_device_location_1 (
   location_id        BIGINT                  NOT NULL AUTO_INCREMENT COMMENT '记录唯一ID',
   device_id          BIGINT                  NOT NULL    COMMENT '设备ID，关联iot_device表',
   lng                DECIMAL(11,7)           NOT NULL    COMMENT '经度（保留7位小数，精度约1厘米）',
   lat                DECIMAL(10,7)           NOT NULL    COMMENT '纬度',
   alt                DECIMAL(8,2) DEFAULT    NULL        COMMENT '海拔（单位：米）',
   speed              DECIMAL(6,2) DEFAULT    NULL        COMMENT '速度（单位：km/h）',
   direction          DECIMAL(5,1) DEFAULT    NULL        COMMENT '方向角（0-360度）',
   record_time       BIGINT                   NOT NULL    COMMENT '设备采集坐标的时间',
   create_time         DATETIME                        COMMENT '数据上传到服务器的时间',
   update_time         DATETIME                        COMMENT '更新时间',
   create_dept         bigint(20)                      COMMENT '创建部门',
   create_by           bigint(20)                      COMMENT '创建者',
   update_by           bigint(20)                      COMMENT '更新者',
   PRIMARY KEY (`location_id`),
-- 核心索引：支持按设备查询某段时间的轨迹
   KEY `idx_device_time` (`device_id`, `record_time`),
-- 辅助索引：用于按时间范围统计全量设备活动
   KEY `idx_record_time` (`record_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备坐标历史记录表，存储位置轨迹';
-- ----------------------------
-- 初始化-智能网联管理
-- ----------------------------
USE `ry-cloud`;
-- 一级菜单
insert into sys_menu values('7', '智能网联', '0', '8', 'iot',             null, '', 1, 0, 'M', '0', '0', '', 'star',     103, 1, sysdate(), null, null, '智能网联目录');
-- 二级菜单
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(171, '船型管理', '7', '1', 'model', 'iot/model/index', 1, 0, 'C', '0', '0', 'iot:model:list', '#', 103, 1, sysdate(), null, null, '船型管理菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(172, '智能船', '7', '2', 'vehicle', 'iot/vehicle/index', 1, 0, 'C', '0', '0', 'iot:vehicle:list', '#', 103, 1, sysdate(), null, null, '智能船菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669350174722, '数据中心', '7', '4', 'brokerMsg', 'iot/brokerMsg/index', 1, 0, 'C', '0', '0', 'iot:brokerMsg:list', '#', 103, 1, sysdate(), null, null, '数据中心菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(173, 'MQTTBroker', '7', '3', 'broker', null, 1, 0, 'M', '0', '0', 'iot:broker:list', '#', 103, 1, sysdate(), null, null, 'MQTTBroker菜单');

-- 三级菜单

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1711, '船型查询', 171, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1712, '船型新增', 171, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1713, '船型修改', 171, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1714, '船型删除', 171, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1715, '船型导出', 171, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:model:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1721, '智能船查询', 172, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1722, '智能船新增', 172, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1723, '智能船修改', 172, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1724, '智能船删除', 172, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1725, '智能船导出', 172, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:vehicle:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369026, '数据中心查询', 1951908669350174722, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369027, '数据中心新增', 1951908669350174722, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369028, '数据中心修改', 1951908669350174722, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369029, '数据中心删除', 1951908669350174722, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1951908669354369030, '数据中心导出', 1951908669350174722, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerMsg:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1731, 'MQTTBroker查询', 173, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1732, 'MQTTBroker新增', 173, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1733, 'MQTTBroker修改', 173, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1734, 'MQTTBroker删除', 173, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1735, 'MQTTBroker导出', 173, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:export',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294593, 'Broker日志', '173', '1', 'brokerLog', 'iot/brokerLog/index', 1, 0, 'C', '0', '0', 'iot:brokerLog:list', '#', 103, 1, sysdate(), null, null, 'Broker日志菜单');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294594, 'Broker日志查询', 1949299436317294593, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294595, 'Broker日志新增', 1949299436317294593, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294596, 'Broker日志修改', 1949299436317294593, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294597, 'Broker日志删除', 1949299436317294593, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1949299436317294598, 'Broker日志导出', 1949299436317294593, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:brokerLog:export',       '#', 103, 1, sysdate(), null, null, '');
