package org.dromara.iot.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;

import java.io.Serial;

/**
 * 载具信息对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("iot_vehicle")
public class IotVehicle extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    private String tenantId;

    /**
     * 载具识别码
     */
    private String mmsi;

    private String vehicleDesc;

    /**
     * 载具型号
     */
    private Long modelId;

    /**
     * 生产日期
     */
    private Date productionTime;

    private Date createTime;
    private Date updateTime;
    private String status;
}
