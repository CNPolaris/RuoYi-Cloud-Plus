package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.ArtifactsProducts;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 软件产品业务对象 artifacts_products
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = ArtifactsProducts.class, reverseConvertGenerate = false)
public class ArtifactsProductsBo extends BaseEntity {

    private Long id;
    /**
     * 软件名称
     */
    @NotBlank(message = "软件名称不能为空", groups = { AddGroup.class, EditGroup.class })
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
