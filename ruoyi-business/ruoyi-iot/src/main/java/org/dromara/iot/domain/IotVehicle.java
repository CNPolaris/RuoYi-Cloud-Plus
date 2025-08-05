package org.dromara.iot.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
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

    /**
     * 备注
     */
    private String remark;

    /**
     * 载具型号
     */
    private Long modelId;

    /**
     * 生产日期
     */
    private Date productionTime;

    /**
     * 有效状态
     */
    private String status;
    /**
     * 在线状态
     */
    private String onLine;

    /**
     * 最新经度
     */
    private BigDecimal latestLng;
    /**
     * 最新纬度
     */
    private BigDecimal latestLat;
    /**
     * 最新坐标更新时间
     */
    private Long latestUpdate;
}
