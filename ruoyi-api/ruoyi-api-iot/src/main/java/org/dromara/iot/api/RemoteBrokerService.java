package org.dromara.iot.api;

public interface RemoteBrokerService {

    /**
     * Broker网关认证
     * @param clientId
     * @param username
     * @param password
     * @return 认证结果 true：成功 false：失败
     */
    Boolean brokerAuth(String clientId, String username, String password);
}
