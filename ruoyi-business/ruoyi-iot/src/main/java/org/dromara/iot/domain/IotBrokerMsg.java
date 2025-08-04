package org.dromara.iot.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.common.tenant.core.TenantEntity;

import java.io.Serial;

/**
 * 数据中心对象 iot_broker_msg
 *
 * @author Poalris
 * @date 2025-08-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("iot_broker_msg")
public class IotBrokerMsg extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    private Integer mmsi;
    /**
     * 话题
     */
    private String topic;

    /**
     * 消息内容
     */
    private String msg;

    /**
     *Date
     */
    private Date timestamp;


}
