package org.dromara.iot.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.config.RabbitConfig;
import org.dromara.iot.config.RabbitTtlQueueConfig;
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.iot.service.IIotBrokerMsgService;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleRabbitConsumer {

    private final IIotBrokerMsgService iotBrokerMsgService;

    /**
     * 普通消息
     */
    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void listenQueue(IotBrokerMsgBo message) {
//        log.info("【消费者】Start consuming data：{}", message.getMsg());
        iotBrokerMsgService.insertByBo(message);
    }
}
