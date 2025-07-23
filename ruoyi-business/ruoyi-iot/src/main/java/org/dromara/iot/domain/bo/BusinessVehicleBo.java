package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.BusinessVehicle;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 载具信息业务对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = BusinessVehicle.class, reverseConvertGenerate = false)
public class BusinessVehicleBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long id;

    /**
     * 载具识别码
     */
    @NotBlank(message = "载具识别码不能为空", groups = { AddGroup.class, EditGroup.class })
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
