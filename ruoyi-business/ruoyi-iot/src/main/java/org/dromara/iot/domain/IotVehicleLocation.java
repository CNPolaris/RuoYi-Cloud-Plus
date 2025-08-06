package org.dromara.iot.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 历史轨迹对象 iot_vehicle_location
 *
 * @author Polaris
 * @date 2025-08-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("iot_vehicle_location")
public class IotVehicleLocation extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录唯一ID
     */
    @TableId(value = "location_id")
    private Long locationId;

    /**
     * 设备ID，关联iot_vehicle表
     */
    private Long vehicleId;

    /**
     * 经度（保留7位小数，精度约1厘米）
     */
    private BigDecimal lng;

    /**
     * 纬度
     */
    private BigDecimal lat;

    /**
     * 海拔（单位：米）
     */
    private BigDecimal alt;

    /**
     * 速度（单位：km/h）
     */
    private BigDecimal speed;

    /**
     * 方向角（0-360度）
     */
    private BigDecimal direction;

    /**
     * 设备采集坐标的时间
     */
    private Long recordTime;


}
