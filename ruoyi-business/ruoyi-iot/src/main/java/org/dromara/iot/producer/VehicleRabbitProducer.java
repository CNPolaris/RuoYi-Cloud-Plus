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
     * @param packet
     */
    public void sendLocationMessage(MAVLinkPacket packet) {
        if (packet.msgid == msg_gps_raw_int.MAVLINK_MSG_ID_GPS_RAW_INT) {
            msg_gps_raw_int msgGpsRawInt = new msg_gps_raw_int(packet);

            IotVehicleLocationBo bo = new IotVehicleLocationBo();
            bo.setLng(BigDecimal.valueOf(msgGpsRawInt.lon * 1e7));
            bo.setLat(BigDecimal.valueOf(msgGpsRawInt.lat * 1e7));
            bo.setAlt(BigDecimal.valueOf(msgGpsRawInt.alt * 1e2));
            bo.setSpeed(BigDecimal.valueOf(msgGpsRawInt.vel * 1e2));
            bo.setDirection(BigDecimal.valueOf(msgGpsRawInt.cog * 1e2));
            bo.setRecordTime(msgGpsRawInt.time_usec);

            log.info("producer send location message, msgid: {}", msgGpsRawInt.msgid);
            // 最近轨迹更新队列
            rabbitTemplate.convertAndSend(RabbitLocationConfig.EXCHANGE_FANOUT_NAME, bo);
        }
    }
}
