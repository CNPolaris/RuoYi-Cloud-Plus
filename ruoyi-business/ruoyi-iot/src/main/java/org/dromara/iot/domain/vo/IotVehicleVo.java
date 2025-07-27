package org.dromara.iot.domain.vo;

import java.util.Date;

import org.dromara.iot.domain.IotVehicle;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 载具信息视图对象 business_vehicle
 *
 * @author Polaris
 * @date 2025-07-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IotVehicle.class)
public class IotVehicleVo implements Serializable {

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
    private String mmsi;

    /**
     * 载具型号
     */
    @ExcelProperty(value = "载具型号")
    private Long modelId;

    private String modelName;

    /**
     * 生产日期
     */
    @ExcelProperty(value = "生产日期")
    private Date productionTime;

    private Date updateTime;

    /**
     * 帐号状态（0正常 1停用）
     */
    private String status;

    private String apiKey;
    /**
     * 客户端密钥
     */
    private String secretKey;
    /**
     * broker有效期开始
     */
    private Date validTimeStart;
    /**
     * broker有效期结束
     */
    private Date validTimeEnd;
    /**
     * broker状态
     */
    private String brokerStatus;

    /**
     * 在线状态（0上线 1下线）
     */
    private String onLine;
}
