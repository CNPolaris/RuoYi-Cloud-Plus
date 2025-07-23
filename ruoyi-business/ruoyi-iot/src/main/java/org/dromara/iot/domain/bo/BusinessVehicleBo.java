package org.dromara.iot.domain.bo;

import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.iot.domain.BusinessVehicle;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 载具管理业务对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BusinessVehicle.class, reverseConvertGenerate = false)
public class BusinessVehicleBo extends BaseEntity {

    /**
     * 载具识别码
     */
    @NotBlank(message = "载具识别码不能为空", groups = { EditGroup.class })
    private String vin;

    /**
     * 载具型号
     */
    @NotNull(message = "载具型号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long modelId;

    /**
     * 生产日期
     */
    private Date productionTime;

}
