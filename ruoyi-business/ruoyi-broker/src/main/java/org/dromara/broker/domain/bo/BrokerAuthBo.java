package org.dromara.broker.domain.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

/**
 * EMQX认证
 *
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 09:17
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class BrokerAuthBo extends BaseEntity {
    /**
     * mqtt连接客户端的id 对应mmsi
     */
    private String clientId;
    /**
     * mqtt连接用户名 对应apiKey
     */
    private String username;
    /**
     * mqtt连接密钥 对应secretKey
     */
    private String password;
}
