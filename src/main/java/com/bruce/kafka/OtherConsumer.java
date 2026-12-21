package com.bruce.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.support.Acknowledgment;

import java.util.List;
import java.util.concurrent.TimeUnit;

//@Service
@Slf4j
public class OtherConsumer {

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}", concurrency = "4")
    public void onMessage(String message) {
        log.warn(message);
    }

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}", clientIdPrefix = "prefix", autoStartup = "true", concurrency = "3")
    public void onMessage(String message, Acknowledgment ack) throws InterruptedException {
        log.warn(message);
        TimeUnit.SECONDS.sleep(1);
        ack.acknowledge();
    }

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    public void onMessage(ConsumerRecord<String, Object> data) {
        log.warn(JsonUtil.toJsonString(data.value()));
    }


    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    /*public void onMessage(List<String> data) {
        log.warn(JsonUtil.toJsonString(data));
    }*/

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    public void onMessage(List<ConsumerRecord<String, Object>> data) {
        log.warn(JsonUtil.toJsonString(data));
    }

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    public void onMessage(ConsumerRecord<String, Object> data, Acknowledgment ack) {
        log.warn(JsonUtil.toJsonString(data));
        ack.acknowledge();
    }

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    public void onMessage(ConsumerRecord<String, Object> data, Acknowledgment ack, Consumer<String, Object> consumer) {
        log.warn(JsonUtil.toJsonString(data));
        ack.acknowledge();
    }

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    public void onMessage(List<ConsumerRecord<String, Object>> data, Acknowledgment ack) {
        log.warn(JsonUtil.toJsonString(data.size()));
        ack.acknowledge();
    }

    //@KafkaListener(topics = "#{'${kafka.topics.my_test_topic}'}", groupId = "#{'${kafka.groups.my_test_group}'}")
    public void onMessage(List<ConsumerRecord<String, Object>> data, Acknowledgment ack, Consumer<String, Object> consumer) {
        log.warn(JsonUtil.toJsonString(data));
        ack.acknowledge();
    }
}
