package org.dromara.iot.producer;
import com.MAVLink.MAVLinkPacket;
import com.MAVLink.common.msg_gps_raw_int;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.config.RabbitConfig;
import org.dromara.iot.config.RabbitLocationConfig;

import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.iot.domain.bo.IotVehicleLocationBo;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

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
    }

    /**
     * 发送轨迹数据
     */
    public void sendLocationMessage(IotVehicleLocationBo bo) {
        rabbitTemplate.convertAndSend(RabbitLocationConfig.EXCHANGE_FANOUT_NAME, null, bo);
    }
}
