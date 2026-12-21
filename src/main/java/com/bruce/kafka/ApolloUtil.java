package com.bruce.kafka;

import com.ctrip.framework.apollo.Config;
import com.ctrip.framework.apollo.ConfigService;
import lombok.extern.slf4j.Slf4j;

/**
 * @author BruceZou
 * @description apollo工具类
 * @date 2023-08-23 16:37
 */
@Slf4j
public class ApolloUtil {

    private static Config INSTANCE = ConfigService.getAppConfig();

    private ApolloUtil() {
    }

    private static Config getInstance() {
        return INSTANCE;
    }

    public static boolean getBooleanProperty(ApolloPropertyEnum apolloPropertyEnum) {
        try {
            boolean value = getInstance().getBooleanProperty(apolloPropertyEnum.getPropertyName(), Boolean.FALSE);
            return value;
        } catch (Exception e) {
            log.error("获取Apollo开关失败，默认返回FALSE，异常堆栈: {}", e.getMessage());
            return false;
        }
    }

    public static String getStringProperty(ApolloPropertyEnum apolloPropertyEnum) {
        String value = StringConst.EMPTY;
        try {
            value = getInstance().getProperty(apolloPropertyEnum.getPropertyName(), value);
            log.info("获取apollo配置,key:{}, value:{}", apolloPropertyEnum.getPropertyName(), value);
            return value;
        } catch (Exception e) {
            log.error("获取Apollo开关失败，默认返回空字串，异常堆栈: {}", e.getMessage());
            return value;
        }
    }
}

