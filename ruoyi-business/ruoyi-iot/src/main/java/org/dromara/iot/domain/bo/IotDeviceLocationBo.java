package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.IotDeviceLocation;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 历史轨迹业务对象 iot_device_location
 *
 * @author Polaris
 * @date 2025-08-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IotDeviceLocation.class, reverseConvertGenerate = false)
public class IotDeviceLocationBo extends BaseEntity {

    /**
     * 设备ID，关联iot_device表
     */
    @NotNull(message = "设备ID，关联iot_device表不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deviceId;

    /**
     * 经度（保留7位小数，精度约1厘米）
     */
    @NotNull(message = "经度（保留7位小数，精度约1厘米）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal lng;

    /**
     * 纬度
     */
    @NotNull(message = "纬度不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotNull(message = "设备采集坐标的时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long recordTime;


}
