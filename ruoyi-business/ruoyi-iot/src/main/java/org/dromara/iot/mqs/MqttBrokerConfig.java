package org.dromara.iot.mqs;

import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.HexUtil;
import com.MAVLink.MAVLinkPacket;
import com.MAVLink.Parser;
import com.MAVLink.common.msg_gps_raw_int;
import com.MAVLink.minimal.msg_heartbeat;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.iot.domain.bo.IotVehicleLocationBo;
import org.dromara.iot.utils.MMSIUtils;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.outbound.MqttPahoMessageHandler;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.PostConstruct;
import org.dromara.iot.producer.VehicleRabbitProducer;

import java.math.BigDecimal;
import java.util.Date;

@Slf4j
@Configuration
@IntegrationComponentScan
@Getter
@Setter
public class MqttBrokerConfig {

    public static final String CHANNEL_NAME_OUT = "mqttOutboundChannel";
    /**
     * 订阅的bean名称
     */
    public static final String CHANNEL_NAME_IN = "mqttInboundChannel";

    public static final String CHANNEL_NAME_MAVLINK = "mqttInboundChannelMavlink";

    private final Parser mavlinkParser = new Parser();

    @Autowired
    private VehicleRabbitProducer rocketProducer;

    @Value("${emqx.brokerHost}")
    private String mqttHost;

    @Value("${emqx.username}")
    private String username;

    @Value("${emqx.password}")
    private String password;

    public static final String CLIENT_ID = "server";

    @PostConstruct
    public void init() {
        log.debug("username:{} password:{} mqttHost:{}",
            this.username, this.password, this.mqttHost);
    }

    /**
     * MQTT连接器选项
     *
     * @return
     */
    @Bean
    public MqttConnectOptions getSenderMqttConnectOptions() {
        MqttConnectOptions options = new MqttConnectOptions();
        // 设置连接的用户名
        if (!username.trim().isEmpty()) {
            options.setUserName(username);
        }
        // 设置连接的密码
        options.setPassword(password.toCharArray());
        // 设置连接的地址
        options.setServerURIs(new String[]{mqttHost});
        // 设置超时时间 单位为秒
        options.setConnectionTimeout(10);
        // 设置会话心跳时间 单位为秒 服务器会每隔1.5*20秒的时间向客户端发送心跳判断客户端是否在线
        // 但这个方法并没有重连的机制
        options.setKeepAliveInterval(20);
        options.setAutomaticReconnect(true);
       return options;
    }

    /**
     * MQTT客户端
     */
    @Bean
    public MqttPahoClientFactory senderMqttClientFactory() {
        DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
        factory.setConnectionOptions(getSenderMqttConnectOptions());
        return factory;
    }

    /**
     * MQTT信息通道（生产者）
     */
    @Bean(name = CHANNEL_NAME_OUT)
    public MessageChannel mqttOutboundChannel() {
        return new DirectChannel();
    }

    /**
     * MQTT消息处理器（生产者）
     */
    @Bean
    @ServiceActivator(inputChannel = CHANNEL_NAME_OUT)
    public MessageHandler mqttOutbound() {
        MqttPahoMessageHandler messageHandler = new MqttPahoMessageHandler(
            CLIENT_ID,
            senderMqttClientFactory());
        messageHandler.setAsync(true);
//        messageHandler.setDefaultTopic(defaultTopic);
        return messageHandler;
    }

    /**
     * MQTT信息通道（消费者）
     */
    @Bean(name = CHANNEL_NAME_IN)
    public MessageChannel mqttInboundChannel() {
        return new DirectChannel();
    }
    /**
     * MQTT信息通道（Mavlink消费者）
     */
    @Bean(name = CHANNEL_NAME_MAVLINK)
    public MessageChannel mqttInboundChannelMavlink() {
        return new DirectChannel();
    }

    /**
     * MQTT消息订阅绑定（消费者）
     */
    @Bean
    public MessageProducer inbound() {
        // 可以同时消费（订阅）多个Topic
        MqttPahoMessageDrivenChannelAdapter adapter =
            new MqttPahoMessageDrivenChannelAdapter(CLIENT_ID+"_sub", senderMqttClientFactory(),
                "/mavlink/#");
        adapter.setCompletionTimeout(5000);

        DefaultPahoMessageConverter converter = new DefaultPahoMessageConverter();
        converter.setPayloadAsBytes(true);

        adapter.setConverter(converter);
        adapter.setQos(1);
        // 设置订阅通道
//        adapter.setOutputChannel(mqttInboundChannel());
        adapter.setOutputChannel(mqttInboundChannelMavlink());
        return adapter;
    }

    /**
     * MQTT消息处理器（消费者）存放到RabbitMQ
     */
    @Bean
    @ServiceActivator(inputChannel = CHANNEL_NAME_IN)
    public MessageHandler handler() {
        return new MessageHandler() {
            @Override
            public void handleMessage(Message<?> message) throws MessagingException {
                String topic = message.getHeaders().get("mqtt_receivedTopic").toString();
                String timestamp = message.getHeaders().get("timestamp").toString();
                String mmsi = MMSIUtils.getMMSIFromTopic(topic, 1);
                if (mmsi == null) {
                    log.error("Error topic: " + topic + "\n");
                    return;
                }

                byte[] payLoad = (byte[])message.getPayload();
                String msg = bytes2HexString(payLoad);
                IotBrokerMsgBo brokerMsg = new IotBrokerMsgBo();
                brokerMsg.setMmsi(Long.valueOf(mmsi));
                brokerMsg.setTopic(topic);
                brokerMsg.setMsg(msg);
                brokerMsg.setTimestamp(Long.valueOf(timestamp));
                rocketProducer.send(brokerMsg);
            }
        };
    }

    /**
     * MQTT消息处理器（Mavlink消费者）
     */
    @Bean
    @ServiceActivator(inputChannel = CHANNEL_NAME_MAVLINK)
    public MessageHandler handlerMavlink() {
        return new MessageHandler() {
            @Override
            public void handleMessage(Message<?> message) throws MessagingException {
                byte[] payLoad = (byte[])message.getPayload();
                for (byte b : payLoad) {
                    // 将字节转换为无符号整数（0-255范围）
                    int c = b & 0xFF;

                    // 调用mavlink_parse_char解析单个字符
                    MAVLinkPacket packet = mavlinkParser.mavlink_parse_char(c);

                    // 如果解析出完整数据包，则处理
                    if (packet != null) {
                        handleMavlinkPacket(packet);
                    }
                }
            }
        };
    }

    /**
     * Mavlink消息处理器
     * @param packet
     */
    private void handleMavlinkPacket(MAVLinkPacket packet) {
        // 处理自定义消息
        if (packet.msgid == msg_heartbeat.MAVLINK_MSG_ID_HEARTBEAT) {
            msg_heartbeat heartbeat = new msg_heartbeat(packet);
        } else if ((packet.msgid == msg_gps_raw_int.MAVLINK_MSG_ID_GPS_RAW_INT)) {
            msg_gps_raw_int msgGpsRawInt = new msg_gps_raw_int(packet);

            IotVehicleLocationBo bo = new IotVehicleLocationBo();
            bo.setLng(BigDecimal.valueOf(msgGpsRawInt.lon).divide(BigDecimal.TEN.pow(7)));
            bo.setLat(BigDecimal.valueOf(msgGpsRawInt.lat).divide(BigDecimal.TEN.pow(7)));
            bo.setAlt(BigDecimal.valueOf(msgGpsRawInt.alt).divide(BigDecimal.TEN.pow(2)));
            bo.setSpeed(BigDecimal.valueOf(msgGpsRawInt.vel).divide(BigDecimal.TEN.pow(2)));
            bo.setDirection(BigDecimal.valueOf(msgGpsRawInt.cog).divide(BigDecimal.TEN.pow(2)));
            bo.setRecordTime(msgGpsRawInt.time_usec);

            log.info("producer send location message, msgid: {}", msgGpsRawInt.msgid);
            rocketProducer.sendLocationMessage(bo);
        }
        else {
            log.info("收到其他类型消息，msgid: " + packet.msgid);
        }
    }

    public static Date convertTimestampToDate(String timestamp) {
        try {
            // 13位时间戳是毫秒级，直接转换为long类型
            long millis = Long.parseLong(timestamp);
            // 使用Date的构造函数创建对象
            return new Date(millis);
        } catch (NumberFormatException e) {
            System.err.println("无效的时间戳格式: " + timestamp);
            return null;
        }
    }

    /**
     * Bytes转String
     * @param b
     * @return
     */
    public static String bytes2HexString(byte[] b) {
        StringBuffer result = new StringBuffer();
        for (int i = 0; i < b.length; i++) {
            result.append(String.format("%02X", b[i]));
        }
        return result.toString().trim();
    }
}
