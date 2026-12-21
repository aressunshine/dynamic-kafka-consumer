package com.bruce.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.listener.MessageListenerContainer;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author BruceZou
 * @description Kafka服务类
 * @date 2023-08-23 17:52
 */
@Slf4j
@Service
public class KafkaService {

    @Resource
    private KafkaListenerEndpointRegistry kafkaListenerEndpointRegistry;

    /**
     * @param id 消费者ID
     * @author BruceZou
     * @date 2023/8/23 16:31
     */
    public void startConsumer(String id) {
        MessageListenerContainer listenerContainer = kafkaListenerEndpointRegistry.getListenerContainer(id);
        if (Objects.isNull(listenerContainer)) {
            return;
        }
        // 判断监听容器是否启动，未启动则将其启动
        boolean isRunning = listenerContainer.isRunning();
        if (!isRunning) {
            log.error("ID：{} 开始启动消费......", id);
            listenerContainer.start();
        }
        listenerContainer.resume();
        log.error("ID：{} 启动消费成功......", id);
    }

    /**
     * @param id 消费者ID
     * @author BruceZou
     * @date 2023/8/23 16:31
     */
    public void pauseConsumer(String id) {
        MessageListenerContainer listenerContainer = kafkaListenerEndpointRegistry.getListenerContainer(id);
        if (Objects.isNull(listenerContainer)) {
            return;
        }
        // paused ==> true
        // 使用pause将不会触发冲平衡，消息会积压
        // listenerContainer.pause();
        // running==> false
        listenerContainer.stop();
        log.error("ID：{} 停止消费成功......", id);
    }
}
