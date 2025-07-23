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

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 载具识别码
     */
    @ExcelProperty(value = "载具识别码")
    private String vin;

    /**
     * 载具型号
     */
    @ExcelProperty(value = "载具型号")
    private Long modelId;

    /**
     * 生产日期
     */
    @ExcelProperty(value = "生产日期")
    private Date productionTime;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;

}
