package org.dromara.broker.producer;
import lombok.extern.slf4j.Slf4j;
import org.dromara.broker.config.RabbitConfig;
import org.dromara.broker.domain.bo.IotBrokerMsgBo;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author xbhog
 */
@Slf4j
@Component
public class VehicleRabbitProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void send(IotBrokerMsgBo message) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, message);
        log.info("【生产者】Message send: " + message.getTopic());
    }
}
