
USE `ry-cloud`;

-- 客户表
CREATE TABLE business_customers (
    id                  BIGINT          NOT NULL        COMMENT '客户ID',
    uuid                CHAR(36)        NOT NULL UNIQUE COMMENT '全局唯一客户标识',       
    name                VARCHAR(100)    NOT NULL        COMMENT '客户姓名',          
    contact_phone       VARCHAR(20)                     COMMENT '联系方式',    
    email               VARCHAR(100)                    COMMENT '电子邮箱',           
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    PRIMARY KEY (id)
) engine=innodb comment = '客户表';

-- 载具型号表
CREATE TABLE business_model (
    id                  BIGINT          NOT NULL        COMMENT '主键',     
    tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
    model               VARCHAR(50)     NOT NULL        COMMENT '载具型号',
    model_desc          VARCHAR(200)    NOT NULL        COMMENT '载具型号描述',
    type                VARCHAR(50)     NOT NULL        COMMENT '载具类型',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    PRIMARY KEY (id)
) engine=innodb comment = '载具型号表';


-- 载具信息表
CREATE TABLE business_vehicle (
    id                  BIGINT          NOT NULL        COMMENT '主键',
    tenant_id           varchar(20)     NOT NULL        COMMENT '租户编号',
    vin                 VARCHAR(20)     not NULL        COMMENT '载具识别码',
    model_id            BIGINT          NOT NULL        COMMENT '载具型号',
    production_time     DATETIME                        COMMENT '生产日期',
    create_time         DATETIME                        COMMENT '创建时间',
    update_time         DATETIME                        COMMENT '更新时间',
    PRIMARY KEY (id)
) engine=innodb comment = '载具信息表';