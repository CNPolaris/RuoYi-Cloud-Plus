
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
    mmsi                VARCHAR(20)     not NULL        COMMENT '载具识别码',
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
