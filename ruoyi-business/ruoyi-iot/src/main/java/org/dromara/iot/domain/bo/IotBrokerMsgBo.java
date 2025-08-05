package org.dromara.iot.domain.bo;

import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 数据中心业务对象 iot_broker_msg
 *
 * @author Poalris
 * @date 2025-08-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IotBrokerMsg.class, reverseConvertGenerate = false)
public class IotBrokerMsgBo extends BaseEntity {

    private Long id;

    private Long mmsi;

    private Date startTime;
    private Date endTime;

    /**
     * 话题
     */
    private String topic;

    /**
     * 消息内容
     */
    private String msg;

    /**
     * 时间戳
     */
    private Long timestamp;

}
