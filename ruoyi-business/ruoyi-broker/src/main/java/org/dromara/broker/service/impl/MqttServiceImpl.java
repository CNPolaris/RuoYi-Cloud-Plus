package org.dromara.broker.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.broker.mqs.MqttGateway;
import org.dromara.broker.service.MqttService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class MqttServiceImpl implements MqttService {

    @Autowired
    private MqttGateway mqttGateway;

}
