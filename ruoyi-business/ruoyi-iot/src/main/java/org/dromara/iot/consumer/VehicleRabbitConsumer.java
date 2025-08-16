package org.dromara.iot.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.iot.config.RabbitConfig;
import org.dromara.iot.config.RabbitLocationConfig;
import org.dromara.iot.domain.bo.IotBrokerMsgBo;
import org.dromara.iot.domain.bo.IotVehicleLocationBo;
import org.dromara.iot.domain.bo.IotVehicleBo;
import org.dromara.iot.service.IIotBrokerMsgService;
import org.dromara.iot.service.IIotVehicleLocationService;
import org.dromara.iot.service.IIotVehicleService;
import org.springframework.amqp.core.Message;
import com.rabbitmq.client.Channel;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleRabbitConsumer {

    private final IIotVehicleService vehicleService;
    private final IIotBrokerMsgService iotBrokerMsgService;
    private final IIotVehicleLocationService iotVehicleLocationService;

    // 使用线程安全的批处理计数器
    private final AtomicInteger batchCounter = new AtomicInteger(0);
    // 重试计数器（线程安全）
    private final Map<Long, AtomicInteger> retryCountMap = new ConcurrentHashMap<>();
    private static final int MAX_RETRIES = 3;

    /**
     * 普通消息消费 最新轨迹队列消费更新坐标
     */
    @RabbitListener(queues = RabbitLocationConfig.QUEUE_NAME_LOCATION, containerFactory = "rabbitListenerContainerFactory")
    public void locationMessageConsumer(IotVehicleLocationBo bo, Channel channel, Message amqpMessage) throws IOException {
        try {
            IotVehicleBo iotVehicleBo = new IotVehicleBo();
            iotVehicleBo.setLatestLat(bo.getLat());
            iotVehicleBo.setLatestLng(bo.getLng());
            iotVehicleBo.setLatestUpdate(bo.getRecordTime());
            iotVehicleBo.setMmsi(iotVehicleBo.getMmsi());
            // 更新
            vehicleService.updateByBoMmsi(iotVehicleBo);
        } catch (Exception e) {
        }
    }

    /**
     * 轨迹数据批量消费到历史轨迹记录中
     */
    @RabbitListener(queues = RabbitLocationConfig.QUEUE_NAME_LOCATION_HISTORY, containerFactory = "batchContainerFactory")
    public void locationHistoryMessageBatchConsumer(List<IotVehicleLocationBo> messages) throws IOException {
        if(messages.isEmpty()) {
            return;
        }
        try {
            iotVehicleLocationService.insertBatchByBoList(messages);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 批量消费 mqtt收到的mavlink原始数据
     */
    @RabbitListener(queues = RabbitConfig.QUEUE_NAME, containerFactory = "batchContainerFactory")
    public void handleBatch(List<IotBrokerMsgBo> messages) throws IOException {

        log.info("count {} ", messages.size());
        if (messages.isEmpty()) {
            return;
        }
        try {
            // 1. 业务处理
            iotBrokerMsgService.insertBatchByBoList(messages);
            // 2. 批量ACK确认
//            ackBatchSuccessfully(channel, deliveryTags);

            // 4. 监控批处理计数（可选）
//            log.info("已处理批次: {}, 数量: {}",
//                batchCounter.incrementAndGet(),
//                messages.size());

        } catch (Exception e) {
            // 5. 错误处理（记录+重试）
//            handleBatchFailure(channel, deliveryTags, e);
        }
    }

}
