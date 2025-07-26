package org.dromara.broker.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.broker.constant.BrokerConstants;
import org.dromara.broker.domain.bo.BrokerAuthBo;
import org.dromara.broker.domain.vo.BrokerAuthVo;
import org.dromara.common.core.domain.R;
import org.dromara.iot.api.RemoteBrokerService;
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
    public R<BrokerAuthVo> auth(@RequestBody BrokerAuthBo brokerAuthBo) {
        if(brokerAuthBo.getClientId().isEmpty()) {
            return R.fail();
        }
        Boolean result = remoteBrokerService.brokerAuth(brokerAuthBo.getClientId(), brokerAuthBo.getUsername(), brokerAuthBo.getPassword());
        BrokerAuthVo brokerAuthVo = new BrokerAuthVo();
        brokerAuthVo.setIs_superuser(false);
        if(result) {
            brokerAuthVo.setResult(BrokerConstants.ALLOW);
            return R.ok(brokerAuthVo);
        }
        brokerAuthVo.setResult(BrokerConstants.DENY);
        return R.ok(brokerAuthVo);
    }
}
