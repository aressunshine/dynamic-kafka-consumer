package com.bruce.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.util.concurrent.ListenableFutureCallback;

/**
 * @author BruceZou
 * @description kafka生产者
 * @date 2023-08-22 19:01
 */
@Service
@Slf4j
public class KafkaProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendMessage(String topic, String message) {
        kafkaTemplate.send(topic, message).addCallback(new ListenableFutureCallback<>() {
            @Override
            public void onSuccess(SendResult<String, Object> result) {
                RecordMetadata recordMetadata = result.getRecordMetadata();
                log.info("发送成功，topic：{}，partition：{}，offset：{}", recordMetadata.topic(), recordMetadata.partition(), recordMetadata.offset());
            }

            @Override
            public void onFailure(Throwable ex) {
                log.error("发送失败，uuid：{}，message：{}", ex.getMessage());
            }
        });
    }
}
