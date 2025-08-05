package org.dromara.iot.consumer;

import com.MAVLink.MAVLinkPacket;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.config.RabbitConfig;
import org.dromara.iot.config.RabbitTtlQueueConfig;
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.iot.service.IIotBrokerMsgService;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleRabbitConsumer {

    private final IIotBrokerMsgService iotBrokerMsgService;

    // 使用线程安全的批处理计数器
    private final AtomicInteger batchCounter = new AtomicInteger(0);
    // 重试计数器（线程安全）
    private final Map<Long, AtomicInteger> retryCountMap = new ConcurrentHashMap<>();
    private static final int MAX_RETRIES = 3;

    /**
     * 普通消息
     */
//    @RabbitListener(queues = RabbitConfig.QUEUE_NAME, containerFactory = "rabbitListenerContainerFactory")
//    public void brokerMsgConsumer1(IotBrokerMsgBo message, Channel channel, Message amqpMessage) throws IOException {
//        try {
//            iotBrokerMsgService.insertByBo(message);
//            // 手动确认消息已处理
//            channel.basicAck(amqpMessage.getMessageProperties().getDeliveryTag(), false);
//        } catch (Exception e) {
//            // 处理失败，拒绝消息并重新入队
//            channel.basicNack(amqpMessage.getMessageProperties().getDeliveryTag(), false, true);
//        }
//    }

    /**
     * 批量消费者
     * @param messages
     * @param channel
     * @throws IOException
     */

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME, containerFactory = "batchContainerFactory")
    public void handleBatch(List<IotBrokerMsgBo> messages) throws IOException {
        if (messages.isEmpty()) {
            return;
        }
        try {
            log.info("count {} ", messages.size());
            // 1. 业务处理
            iotBrokerMsgService.insertBatchByBoList(messages);
            // 2. 批量ACK确认
//            ackBatchSuccessfully(channel, deliveryTags);

            // 4. 监控批处理计数（可选）
            log.info("已处理批次: {}, 数量: {}",
                batchCounter.incrementAndGet(),
                messages.size());

        } catch (Exception e) {
            // 5. 错误处理（记录+重试）
//            handleBatchFailure(channel, deliveryTags, e);
        }
    }

}
