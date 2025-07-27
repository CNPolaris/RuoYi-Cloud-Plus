package org.dromara.iot.api.domain.bo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
public class RemoteEventInfoBo implements Serializable {
    /**
     * 客户端ID
     */
    private String clientId;

    /**
     * 消息目的用户名
     */
    private String username;

    /**
     * 客户端的 IPAddress 和 Port
     */private String peerName;

    /**
     * 操作时间
     */
    private Date logTime;

    /**
     * 完成时间
     */private String costTime;

    /**
     * 事件类型
     */
    private String eventType;


}
