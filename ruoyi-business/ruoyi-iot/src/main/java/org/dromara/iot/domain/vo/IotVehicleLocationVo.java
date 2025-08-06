package org.dromara.iot.domain.vo;

import java.math.BigDecimal;
import org.dromara.iot.domain.IotVehicleLocation;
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
 * 历史轨迹视图对象 iot_vehicle_location
 *
 * @author Polaris
 * @date 2025-08-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IotVehicleLocation.class)
public class IotVehicleLocationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 设备ID，关联iot_vehicle表
     */
    @ExcelProperty(value = "设备ID，关联iot_vehicle表")
    private Long vehicleId;

    /**
     * 经度（保留7位小数，精度约1厘米）
     */
    @ExcelProperty(value = "经度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "保=留7位小数，精度约1厘米")
    private BigDecimal lng;

    /**
     * 纬度
     */
    @ExcelProperty(value = "纬度")
    private BigDecimal lat;

    /**
     * 海拔（单位：米）
     */
    @ExcelProperty(value = "海拔", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "单=位：米")
    private BigDecimal alt;

    /**
     * 速度（单位：km/h）
     */
    @ExcelProperty(value = "速度", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "单=位：km/h")
    private BigDecimal speed;

    /**
     * 方向角（0-360度）
     */
    @ExcelProperty(value = "方向角", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=-360度")
    private BigDecimal direction;

    /**
     * 设备采集坐标的时间
     */
    @ExcelProperty(value = "设备采集坐标的时间")
    private Long recordTime;


}
