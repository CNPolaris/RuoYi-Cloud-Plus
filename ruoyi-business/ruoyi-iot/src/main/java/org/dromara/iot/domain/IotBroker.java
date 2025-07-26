package org.dromara.iot.domain;

import lombok.NoArgsConstructor;
import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * MQTTBroker对象 iot_broker
 *
 * @author Polaris
 * @date 2025-07-25
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("iot_broker")
public class IotBroker extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 载具唯一识别码（客户端id）
     */
    private String mmsi;

    private String apiKey;
    /**
     * 客户端密钥
     */
    private String secretKey;

    /**
     * 状态（0正常 1停用）
     */
    private String status;

    /**
     * 有效期开始时间
     */
    private Date validTimeStart;

    /**
     * 有效期结束时间
     */
    private Date validTimeEnd;


}
