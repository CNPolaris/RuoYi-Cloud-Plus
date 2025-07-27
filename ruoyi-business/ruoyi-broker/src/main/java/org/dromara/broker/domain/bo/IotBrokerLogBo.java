package org.dromara.broker.domain.bo;

import org.dromara.broker.domain.IotBrokerLog;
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
 * Broker日志业务对象 iot_broker_log
 *
 * @author Polaris
 * @date 2025-07-27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IotBrokerLog.class, reverseConvertGenerate = false)
public class IotBrokerLogBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 客户端ID
     */
    @NotBlank(message = "客户端ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String clientId;

    /**
     * 消息目的用户名
     */
    @NotBlank(message = "消息目的用户名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String username;

    /**
     * 客户端的 IPAddress 和 Port
     */
    @NotBlank(message = "客户端的 IPAddress 和 Port不能为空", groups = { AddGroup.class, EditGroup.class })
    private String peerName;

    /**
     * 操作时间
     */
    private Date logTime;

    /**
     * 完成时间
     */
    @NotBlank(message = "完成时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private String costTime;

    /**
     * 事件类型
     */
    private String eventType;

    private String eventDesc;
}
