package com.bruce.kafka;

import com.ctrip.framework.apollo.model.ConfigChange;
import com.ctrip.framework.apollo.model.ConfigChangeEvent;
import com.ctrip.framework.apollo.spring.annotation.ApolloConfigChangeListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author BruceZou
 * @description apollo变更监听器
 * @date 2023-08-23 16:15
 */
@Slf4j
@Component
public class ApolloChangeListener {

    @Autowired
    private KafkaService kafkaService;

    @ApolloConfigChangeListener
    private void apolloChangeListener(ConfigChangeEvent configChangeEvent) {
        for (String key : configChangeEvent.changedKeys()) {
            ConfigChange change = configChangeEvent.getChange(key);
            String propertyName = change.getPropertyName();
            String oldValue = change.getOldValue();
            String newValue = change.getNewValue();
            log.info("检测到配置文件更新，propertyName：{}，oldValue：{}，newValue：{}", propertyName, oldValue, newValue);
            if (!ApolloPropertyEnum.getAllPropertyName().contains(propertyName)) {
                continue;
            }
            Boolean enable = Boolean.valueOf(newValue);
            if (enable) {
                kafkaService.startConsumer(propertyName);
            } else {
                kafkaService.pauseConsumer(propertyName);
            }
        }
    }
}

