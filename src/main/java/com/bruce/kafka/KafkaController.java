package com.bruce.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Value("${kafka.topics.my_test_topic}")
    private String myTestTopic;

    @Value("${kafka.topics.my_topic}")
    private String myTopic;

    @Autowired
    private KafkaProducer kafkaProducer;

    @GetMapping("/send_message")
    public String sendMessage(@RequestParam Integer num) {
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>发送开始>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        for (int i = 0; i < num; i++) {
            String uuid = UUID.randomUUID().toString().replaceAll("-", "");
            Person person = new Person(uuid, "Bruce-" + String.format("%08d", i + 1));
            kafkaProducer.sendMessage(myTestTopic, JsonUtil.toJsonString(person));
        }
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>发送完成>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        return "Ok";
    }

    @GetMapping("/send_goods")
    public String sendGoods(@RequestParam Integer num) {
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>发送Goods开始>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        for (int i = 0; i < num; i++) {
            String uuid = UUID.randomUUID().toString().replaceAll("-", "");
            Goods goods = new Goods(uuid, "测试商品-" + String.format("%08d", i + 1), new BigDecimal(String.valueOf(0.01D)));
            kafkaProducer.sendMessage(myTopic, JsonUtil.toJsonString(goods));
        }
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>发送Goods完成>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        return "Ok";
    }
}
