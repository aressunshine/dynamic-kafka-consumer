package com.bruce.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * @author BruceZou
 * @description 启动时运行
 * @date 2023-08-23 17:50
 */
@Slf4j
@Component
public class StartConsumerRunner implements ApplicationRunner {

    @Autowired
    private KafkaService kafkaService;

    @Override
    public void run(ApplicationArguments args) {
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>系统启动>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        ApolloPropertyEnum[] values = ApolloPropertyEnum.values();
        for (ApolloPropertyEnum propertyEnum : values) {
            boolean enable = ApolloUtil.getBooleanProperty(propertyEnum);
            if (enable) {
                kafkaService.startConsumer(propertyEnum.getPropertyName());
            }
        }
    }
}
