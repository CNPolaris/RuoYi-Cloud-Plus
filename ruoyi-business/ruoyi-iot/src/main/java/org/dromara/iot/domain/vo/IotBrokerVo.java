package org.dromara.iot.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.iot.domain.IotBroker;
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
 * MQTTBroker视图对象 iot_broker
 *
 * @author Polaris
 * @date 2025-07-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IotBroker.class)
public class IotBrokerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 载具唯一识别码（客户端id）
     */
    @ExcelProperty(value = "载具唯一识别码", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "客=户端id")
    private String mmsi;

    private String apiKey;
    /**
     * 客户端密钥
     */
    @ExcelProperty(value = "客户端密钥")
    private String secretKey;

    /**
     * 状态（0正常 1停用）
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;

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

    /**
     * 有效期开始时间
     */
    @ExcelProperty(value = "有效期开始时间")
    private Date validTimeStart;

    /**
     * 有效期结束时间
     */
    @ExcelProperty(value = "有效期结束时间")
    private Date validTimeEnd;


}
