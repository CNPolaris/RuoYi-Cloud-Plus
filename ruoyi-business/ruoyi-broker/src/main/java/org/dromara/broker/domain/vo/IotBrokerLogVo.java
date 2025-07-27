package org.dromara.broker.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.broker.domain.IotBrokerLog;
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
 * Broker日志视图对象 iot_broker_log
 *
 * @author Polaris
 * @date 2025-07-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IotBrokerLog.class)
public class IotBrokerLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 客户端ID
     */
    @ExcelProperty(value = "客户端ID")
    private String clientId;

    /**
     * 消息目的用户名
     */
    @ExcelProperty(value = "消息目的用户名")
    private String username;

    /**
     * 客户端的 IPAddress 和 Port
     */
    @ExcelProperty(value = "客户端的 IPAddress 和 Port")
    private String peerName;

    /**
     * 操作时间
     */
    @ExcelProperty(value = "操作时间")
    private Date logTime;

    /**
     * 完成时间
     */
    @ExcelProperty(value = "完成时间")
    private String costTime;

    /**
     * 事件类型
     */
    @ExcelProperty(value = "事件类型")
    private String eventType;


}
