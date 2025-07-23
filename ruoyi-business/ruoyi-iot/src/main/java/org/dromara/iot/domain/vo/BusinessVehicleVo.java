package org.dromara.iot.domain.vo;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.iot.domain.BusinessVehicle;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serializable;


/**
 * 载具管理视图对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BusinessVehicle.class)
public class BusinessVehicleVo implements Serializable {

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
