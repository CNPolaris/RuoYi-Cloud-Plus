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
    private String clientId;
    private String username;
    private String password;
}
