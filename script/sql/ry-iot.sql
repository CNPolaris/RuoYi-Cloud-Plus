
USE `ry-cloud`;

-- 载具型号表
CREATE TABLE iot_model (
    id                  BIGINT          NOT NULL        COMMENT '主键',
    tenant_id         varchar(20)       not null        comment '租户编号',
    model               VARCHAR(50)     NOT NULL        COMMENT '载具型号',
    model_desc          VARCHAR(200)                    COMMENT '载具型号描述',
    type                VARCHAR(50)     NOT NULL        COMMENT '载具类型',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者',
    status              char(1)       default '0'         COMMENT '状态（0正常 1停用）',
    PRIMARY KEY (id)
) engine=innodb comment = '载具型号表';


-- 载具信息表
CREATE TABLE iot_vehicle (
    id                  BIGINT          NOT NULL        COMMENT '主键',
    tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
    mmsi                VARCHAR(20)     UNIQUE NOT NULL        COMMENT '载具唯一识别码',
    vehicle_desc        VARCHAR(200)                    COMMENT '备注',
    model_id            BIGINT          NOT NULL        COMMENT '载具型号',
    production_time     DATETIME                        COMMENT '生产日期',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    status              char(1)         default '0'     COMMENT '状态（0正常 1停用）',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者',
    PRIMARY KEY (id)
) engine=innodb comment = '载具信息表';

-- broker校验表
CREATE TABLE iot_broker (
    id                  BIGINT          AUTO_INCREMENT PRIMARY KEY        COMMENT '主键',
    tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
    mmsi                VARCHAR(20)     UNIQUE NOT NULL        COMMENT '载具唯一识别码（客户端id）',
    client_secret       VARCHAR(20)     NOT NULL        COMMENT '客户端密钥',
    status              char(1)         default '0'     COMMENT '状态（0正常 1停用）',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    valid_time_start    DATETIME                        COMMENT '有效期开始时间',
    valid_time_end      DATETIME                        COMMENT '有效期结束时间',
    create_dept         bigint(20)                      COMMENT '创建部门',
    create_by           bigint(20)                      COMMENT '创建者',
    update_by           bigint(20)                      COMMENT '更新者',
    FOREIGN KEY (mmsi) REFERENCES iot_vehicle(mmsi)
) engine=innodb comment = 'Broker信息表';

-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1948572860294234114, 'MQTTBroker', '0', '1', 'broker', 'iot/broker/index', 1, 0, 'C', '0', '0', 'iot:broker:list', '#', 103, 1, sysdate(), null, null, 'MQTTBroker菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1948572860298428418, 'MQTTBroker查询', 1948572860294234114, '1',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1948572860298428419, 'MQTTBroker新增', 1948572860294234114, '2',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1948572860298428420, 'MQTTBroker修改', 1948572860294234114, '3',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1948572860298428421, 'MQTTBroker删除', 1948572860294234114, '4',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1948572860298428422, 'MQTTBroker导出', 1948572860294234114, '5',  '#', '', 1, 0, 'F', '0', '0', 'iot:broker:export',       '#', 103, 1, sysdate(), null, null, '');
