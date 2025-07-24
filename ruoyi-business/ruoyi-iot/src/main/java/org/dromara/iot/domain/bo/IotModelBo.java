package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.IotModel;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 载具型号业务对象 business_model
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IotModel.class, reverseConvertGenerate = false)
public class IotModelBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 载具型号
     */
    @NotBlank(message = "载具型号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String model;

    /**
     * 载具型号描述
     */
    @NotBlank(message = "载具型号描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String modelDesc;

    /**
     * 载具类型
     */
    @NotBlank(message = "载具类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;


}
