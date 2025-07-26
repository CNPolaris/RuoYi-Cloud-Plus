package org.dromara.broker.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.broker.constant.BrokerConstants;
import org.dromara.broker.domain.bo.BrokerAuthBo;
import org.dromara.broker.domain.vo.BrokerAuthVo;
import org.dromara.common.core.domain.R;
import org.dromara.iot.api.RemoteBrokerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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

    @DubboReference
    private RemoteBrokerService remoteBrokerService;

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
        } else {
            brokerAuthVo.setResult(BrokerConstants.DENY);
        }
        return ResponseEntity.status(HttpStatus.OK).body(brokerAuthVo);
    }
}
