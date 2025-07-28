package org.dromara.broker.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.broker.service.MqttService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.stereotype.Service;
import org.eclipse.paho.client.mqttv3.MqttClient;

@Slf4j
@RequiredArgsConstructor
@Service
public class MqttServiceImpl implements MqttService {

    @Autowired
    @Qualifier("mqttClient")
    private MqttClient mqttClient;
}
