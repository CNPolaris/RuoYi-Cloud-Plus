package org.dromara.broker.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.broker.domain.bo.BrokerAuthBo;
import org.dromara.broker.domain.vo.BrokerAuthVo;
import org.dromara.common.core.domain.R;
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
@RequestMapping("/broker")
public class BrokerAuthController {

    @PostMapping("/auth")
    public R<BrokerAuthVo> auth(@RequestBody BrokerAuthBo brokerAuthBo) {
        if(brokerAuthBo.getClientId().isEmpty()) {
            return R.fail();
        }
        return R.ok();
    }
}
