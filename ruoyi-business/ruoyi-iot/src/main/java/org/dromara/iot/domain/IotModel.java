package org.dromara.iot.domain;

import lombok.NoArgsConstructor;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.Date;

/**
 * 载具型号对象 business_model
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("iot_model")
public class IotModel extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    private String tenantId;

    /**
     * 载具型号
     */
    private String modelName;

    /**
     * 载具型号描述
     */
    private String modelDesc;

    /**
     * 载具类型
     */
    private String modelType;

    private String status;


    private Date createTime;

    private Date updateTime;
}
