package com.bruce.kafka;

import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * @author BruceZou
 * @description apollo属性枚举
 * @date 2023-08-23 16:38
 */
public enum ApolloPropertyEnum {

    MY_TEST_GROUP_ID_1("MY_TEST_GROUP_ID_1", "我的消费组ID1"),

    MY_TEST_GROUP_ID_2("MY_TEST_GROUP_ID_2", "我的消费组ID2");

    @Getter
    private final String propertyName;

    @Getter
    private final String description;

    ApolloPropertyEnum(String propertyName, String description) {
        this.propertyName = propertyName;
        this.description = description;
    }

    public static List<String> getAllPropertyName(){
        return Arrays.stream(ApolloPropertyEnum.values()).map(ApolloPropertyEnum::getPropertyName).toList();
    }
}
