package org.dromara.iot.domain.vo;

import org.dromara.iot.domain.ArtifactsProducts;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 软件产品视图对象 artifacts_products
 *
 * @author Polaris
 * @date 2025-08-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ArtifactsProducts.class)
public class ArtifactsProductsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 软件名称
     */
    @ExcelProperty(value = "软件名称")
    private String name;

    /**
     * 软件描述
     */
    @ExcelProperty(value = "软件描述")
    private String description;

    /**
     * 软件图标URL
     */
    @ExcelProperty(value = "软件图标URL")
    private String logoUrl;

    /**
     * 软件下载站点URL
     */
    @ExcelProperty(value = "软件下载站点URL")
    private String homepageUrl;

    /**
     * 软件状态(active, inactive, deprecated)
     */
    @ExcelProperty(value = "软件状态(active, inactive, deprecated)")
    private String status;


}
