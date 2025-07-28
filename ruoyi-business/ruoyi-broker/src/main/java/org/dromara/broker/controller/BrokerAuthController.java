package org.dromara.broker.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.broker.constant.BrokerConstants;
import org.dromara.broker.domain.bo.BrokerAuthBo;
import org.dromara.broker.domain.bo.IotBrokerLogBo;
import org.dromara.broker.domain.vo.BrokerAuthVo;
import org.dromara.broker.service.IIotBrokerEventService;
import org.dromara.common.core.domain.R;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.iot.api.RemoteBrokerService;
import org.dromara.resource.api.RemoteMessageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * EMQX校验控制器
 *
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 09:22
 **/
@Slf4j
@RequiredArgsConstructor
@RestController
public class BrokerAuthController {

    private final ScheduledExecutorService scheduledExecutorService;

    @DubboReference
    private RemoteBrokerService remoteBrokerService;

    @DubboReference(stub = "true")
    private final RemoteMessageService remoteMessageService;

    private final IIotBrokerEventService eventService;

    /**
     * Broker client连接前验证，验证不通过无法进行下一步
     * @param brokerAuthBo
     * @return
     */
    @PostMapping("/auth")
    public ResponseEntity<BrokerAuthVo> auth(@RequestBody BrokerAuthBo brokerAuthBo) {
        BrokerAuthVo brokerAuthVo = new BrokerAuthVo();
        brokerAuthVo.setIs_superuser(false);
        if(brokerAuthBo.getClientId().isEmpty()) {
            brokerAuthVo.setResult(BrokerConstants.DENY);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(brokerAuthVo);
        }
        Boolean result = remoteBrokerService.brokerAuth(brokerAuthBo.getClientId(), brokerAuthBo.getUsername(), brokerAuthBo.getPassword());

        if(result) {
            brokerAuthVo.setResult(BrokerConstants.ALLOW);
            scheduledExecutorService.schedule(()->{
                remoteMessageService.publishAll("updateVehicle");
            }, 1, TimeUnit.SECONDS);
        } else {
            brokerAuthVo.setResult(BrokerConstants.DENY);
        }
        return ResponseEntity.status(HttpStatus.OK).body(brokerAuthVo);
    }


    /**
     * broker 事件触发器
     */
    @RepeatSubmit()
    @PostMapping("/event")
    public R<Void> add(@RequestBody IotBrokerLogBo bo) {
        eventService.handlerBrokerEvent(bo);
        return R.ok();
    }
}
