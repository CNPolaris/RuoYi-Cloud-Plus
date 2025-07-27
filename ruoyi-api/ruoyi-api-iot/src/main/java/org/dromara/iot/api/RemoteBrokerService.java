package org.dromara.iot.api;

public interface RemoteBrokerService {

    Boolean brokerAuth(String mmsi, String apiKey, String secretKey);
}
