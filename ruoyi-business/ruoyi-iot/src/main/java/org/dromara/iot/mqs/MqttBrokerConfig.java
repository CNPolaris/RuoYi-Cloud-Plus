package org.dromara.iot.mqs;

import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.HexUtil;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.domain.IotBrokerMsg;
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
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
     * MQTT消息订阅绑定（消费者）
     */
    @Bean
    public MessageProducer inbound() {
        // 可以同时消费（订阅）多个Topic
        MqttPahoMessageDrivenChannelAdapter adapter =
            new MqttPahoMessageDrivenChannelAdapter(CLIENT_ID+"c", senderMqttClientFactory(),
                "/mavlink/#");
        adapter.setCompletionTimeout(5000);
        DefaultPahoMessageConverter converter = new DefaultPahoMessageConverter();
        converter.setPayloadAsBytes(true);
        adapter.setConverter(converter);
        adapter.setQos(1);
        // 设置订阅通道
        adapter.setOutputChannel(mqttInboundChannel());
        return adapter;
    }

    /**
     * MQTT消息处理器（消费者）
     */
    @Bean
    @ServiceActivator(inputChannel = CHANNEL_NAME_IN)
    public MessageHandler handler() {
        return new MessageHandler() {
            @Override
            public void handleMessage(Message<?> message) throws MessagingException {
                String clientId = message.getHeaders().toString();
                String topic = message.getHeaders().get("mqtt_receivedTopic").toString();
                String timestamp = message.getHeaders().get("timestamp").toString();
                byte[] payLoad = (byte[])message.getPayload();
                String msg = bytes2HexString(payLoad);
//                log.info("\n--------------------START-------------------\n" +
//                    "接收到订阅消息:\nclient:" + clientId +"\ntopic:" + topic + "\nmessage:" + msg +
//                    "\n---------------------END--------------------");
                IotBrokerMsgBo brokerMsg = new IotBrokerMsgBo();
                String mmsi = MMSIUtils.getMMSIFromTopic(topic, 1);
                if (mmsi == null) {
                    log.error("Error topic: " + topic + "\n");
                    return;
                }
                brokerMsg.setMmsi(Integer.valueOf(mmsi));
                brokerMsg.setTopic(topic);
                brokerMsg.setMsg(msg);
                brokerMsg.setTimestamp(convertTimestampToDate(timestamp));
                rocketProducer.send(brokerMsg);
            }
        };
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

    public static String bytes2HexString(byte[] b) {
        StringBuffer result = new StringBuffer();
        for (int i = 0; i < b.length; i++) {
            result.append(String.format("%02X", b[i]));
        }
        return result.toString().trim();
    }
}
