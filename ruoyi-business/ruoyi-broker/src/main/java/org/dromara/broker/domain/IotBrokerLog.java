package org.dromara.broker.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * Broker日志对象 iot_broker_log
 *
 * @author Polaris
 * @date 2025-07-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("iot_broker_log")
public class IotBrokerLog extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 客户端ID
     */
    private String clientId;

    /**
     * 消息目的用户名
     */
    private String username;

    /**
     * 客户端的 IPAddress 和 Port
     */
    private String peerName;

    /**
     * 操作时间
     */
    private Date logTime;

    /**
     * 完成时间
     */
    private String costTime;

    /**
     * 事件类型
     */
    private String eventType;

    private String eventDesc;
}
