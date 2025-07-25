package org.dromara.iot.domain.vo;

import org.dromara.iot.domain.IotModel;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 载具型号视图对象 business_model
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IotModel.class)
public class IotModelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 载具型号
     */
    @ExcelProperty(value = "载具型号")
    private String modelName;

    /**
     * 载具型号描述
     */
    @ExcelProperty(value = "载具型号描述")
    private String modelDesc;

    /**
     * 载具类型
     */
    @ExcelProperty(value = "载具类型")
    private String modelType;

    private String status;

    private Date createTime;

    private Date updateTime;
}
