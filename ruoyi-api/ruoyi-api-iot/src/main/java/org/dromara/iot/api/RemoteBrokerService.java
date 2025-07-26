package org.dromara.iot.api;

public interface RemoteBrokerService {

    Boolean brokerAuth(String mmsi, String apiKey, String secretKey);

//    TODO: 增加登录验证日志
}
