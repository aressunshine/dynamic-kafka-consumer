package com.bruce.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class KafkaConsumer {

    @KafkaListener(
            id = "#{'${kafka.consumer.my_test_id}'}",
            topics = "#{'${kafka.topics.my_test_topic}'}",
            groupId = "#{'${kafka.groups.my_test_group}'}",
            autoStartup = "false",
            concurrency = "1",
            idIsGroup = false
    )
    public void onMessage(ConsumerRecord<String, Object> data, Acknowledgment ack) throws InterruptedException {
        log.warn("topic：{}，partition：{}，offset：{}，value：{}", data.topic(), data.partition(), data.offset(), data.value());
        TimeUnit.MILLISECONDS.sleep(100);
        ack.acknowledge();
    }

    @KafkaListener(
            id = "#{'${kafka.consumer.my_id}'}",
            topics = "#{'${kafka.topics.my_topic}'}",
            groupId = "#{'${kafka.groups.my_group}'}",
            autoStartup = "true",
            concurrency = "1",
            idIsGroup = false
    )
    public void consumeMyTopic(ConsumerRecord<String, Object> data, Acknowledgment ack) throws InterruptedException {
        log.warn("topic：{}，partition：{}，offset：{}，value：{}", data.topic(), data.partition(), data.offset(), data.value());
        TimeUnit.MILLISECONDS.sleep(100);
        ack.acknowledge();
    }
}


