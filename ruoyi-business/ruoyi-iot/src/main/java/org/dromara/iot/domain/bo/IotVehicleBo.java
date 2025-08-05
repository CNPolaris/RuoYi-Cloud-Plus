package org.dromara.iot.domain.bo;

import lombok.NoArgsConstructor;
import org.dromara.iot.domain.IotVehicle;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 载具信息业务对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IotVehicle.class, reverseConvertGenerate = false)
public class IotVehicleBo extends BaseEntity {

    /**
     * 主键
     */
    private Long id;

    /**
     * 载具识别码
     */
    private String mmsi;

    /**
     * 载具型号
     */
    @NotNull(message = "载具型号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long modelId;

    /**
     * 生产日期
     */
    private Date productionTime;

    /**
     * 有效期开始时间
     */
    private Date validTimeStart;
    /**
     * 有效期结束时间
     */
    private Date validTimeEnd;
    /**
     * 有效状态
     */
    private String status;
    /**
     * 备注
     */
    private String remark;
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
