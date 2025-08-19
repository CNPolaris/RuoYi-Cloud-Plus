package org.dromara.iot.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 软件产品对象 artifacts_products
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("artifacts_products")
public class ArtifactsProducts extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 软件名称
     */
    private String name;

    /**
     * 软件描述
     */
    private String description;

    /**
     * 软件图标URL
     */
    private String logoUrl;

    /**
     * 软件下载站点URL
     */
    private String homepageUrl;

    /**
     * 软件状态(active, inactive, deprecated)
     */
    private String status;


}
