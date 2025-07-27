package org.dromara.broker.service.impl;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.broker.constant.BrokerConstants;
import org.dromara.broker.domain.bo.IotBrokerLogBo;
import org.dromara.broker.service.IIotBrokerEventService;
import org.dromara.broker.service.IIotBrokerLogService;
import org.dromara.iot.api.RemoteVehicleService;
import org.dromara.iot.api.domain.bo.RemoteEventInfoBo;
import org.dromara.system.api.domain.bo.RemoteSocialBo;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class IotBrokerEventService implements IIotBrokerEventService {
    private final IIotBrokerLogService logService;

    @DubboReference
    private RemoteVehicleService remoteVehicleService;

    @Override
    public void handlerBrokerEvent(IotBrokerLogBo bo) {

        RemoteEventInfoBo eventInfoBo = BeanUtil.toBean(bo, RemoteEventInfoBo.class);
        // 连接成功事件
        if(bo.getEventType().equals(BrokerConstants.EVENT_CONNECTED)) {
            remoteVehicleService.updateVehicleOnline(eventInfoBo);
        } else if(bo.getEventType().equals(BrokerConstants.EVENT_DISCONNECTED)) {
            // 连接失败事件
            remoteVehicleService.updateVehicleOffline(eventInfoBo);
        } else {

        }
        // 插入日志
        logService.insertByBo(bo);
    }
}
