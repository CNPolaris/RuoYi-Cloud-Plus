package org.dromara.iot.service;

import org.dromara.iot.domain.bo.IotBrokerLogBo;

public interface IIotBrokerEventService {

    /**
     * EMQX事件监听处理
     * @param bo
     */
    void handlerBrokerEvent(IotBrokerLogBo bo);
}
