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
