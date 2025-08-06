package org.dromara.iot.api;

/**
 * EMQX API调用接口
 */
public interface RemoteEmqxService {

    /**
     * 调用API踢出客户端连接
     * @param clientId
     * @return
     */
    Boolean denyClientApi(String clientId);
}
