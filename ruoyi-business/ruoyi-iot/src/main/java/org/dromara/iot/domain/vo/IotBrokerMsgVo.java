package org.dromara.iot.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.iot.domain.IotBrokerMsg;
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
 * 数据中心视图对象 iot_broker_msg
 *
 * @author Poalris
 * @date 2025-08-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IotBrokerMsg.class)
public class IotBrokerMsgVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private Integer mmsi;

    /**
     * 话题
     */
    @ExcelProperty(value = "话题")
    private String topic;

    /**
     * 消息内容
     */
    @ExcelProperty(value = "消息内容")
    private String msg;

    /**
     * 时间戳
     */
    @ExcelProperty(value = "时间戳")
    private Date timestamp;


}
