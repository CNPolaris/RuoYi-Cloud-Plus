package org.dromara.iot.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Configuration
public class RabbitLocationConfig {

    public static final String EXCHANGE_FANOUT_NAME = "demo-exchange-fanout";

    // 最近轨迹队列
    public static final String QUEUE_NAME_LOCATION = "location-queue";
    public static final String QUEUE_NAME_LOCATION_HISTORY = "location-history-queue";

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(EXCHANGE_FANOUT_NAME);
    }

    /**
     * 最近轨迹队列
     */
    @Bean
    public Queue locationQueue() {
        return new Queue(QUEUE_NAME_LOCATION, false);
    }

    /**
     * 历史轨迹队列
     */
    @Bean
    public Queue locationHistoryQueue() {
        return new Queue(QUEUE_NAME_LOCATION_HISTORY, false);
    }

    /**
     * 绑定共享交换机 绑定轨迹数据到最近轨迹队列
     * @param locationQueue 最近轨迹队列
     * @param fanoutExchange 共享交换机
     */
    @Bean
    public Binding bindingLocation(Queue locationQueue, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(locationQueue).to(fanoutExchange);
    }

    /**
     * 绑定共享交换机 绑定轨迹数据到历史轨迹队列
     * @param locationHistoryQueue 历史轨迹队列
     * @param fanoutExchange    共享交换机
     */
    @Bean
    public Binding bindingLocationHistory(Queue locationHistoryQueue, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(locationHistoryQueue).to(fanoutExchange);
    }

}
