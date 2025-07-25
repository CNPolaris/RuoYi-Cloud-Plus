package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.IotBroker;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * MQTTBroker业务对象 iot_broker
 *
 * @author Polaris
 * @date 2025-07-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IotBroker.class, reverseConvertGenerate = false)
public class IotBrokerBo extends BaseEntity {

    /**
     * 主键
     */
    private Long id;

    /**
     * 载具唯一识别码（客户端id）
     */
    private String mmsi;

    /**
     * 客户端密钥
     */
    private String clientSecret;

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
