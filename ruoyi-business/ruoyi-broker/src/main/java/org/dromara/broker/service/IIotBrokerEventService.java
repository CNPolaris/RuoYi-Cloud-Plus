package org.dromara.broker.service;

import org.dromara.broker.domain.bo.IotBrokerLogBo;

public interface IIotBrokerEventService {

    /**
     * EMQX事件监听处理
     * @param bo
     */
    void handlerBrokerEvent(IotBrokerLogBo bo);
}
