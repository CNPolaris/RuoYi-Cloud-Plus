package org.dromara.iot.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 载具信息对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("business_vehicle")
public class BusinessVehicle extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 载具识别码
     */
    private String vin;

    /**
     * 载具型号
     */
    private Long modelId;

    /**
     * 生产日期
     */
    private Date productionTime;


}
