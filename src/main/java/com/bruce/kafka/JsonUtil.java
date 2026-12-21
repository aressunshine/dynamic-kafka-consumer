package com.bruce.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author BruceZou
 * @description Json工具类
 * @date 2023-08-22 22:51
 */
public class JsonUtil {
    private static ObjectMapper INSTANCE = new ObjectMapper();

    private JsonUtil() {
    }

    private static ObjectMapper getInstance() {
        return INSTANCE;
    }

    /**
     * 转换为json字符串
     *
     * @param t 对象
     * @return java.lang.String
     * @author BruceZou
     * @date 2023/8/22 22:58
     */
    public static <T> String toJsonString(T t) {
        try {
            return getInstance().writeValueAsString(t);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("序列化为string失败");
        }
    }

    /**
     * 将string解析成对象
     *
     * @param json  json字符串
     * @param clazz 字节码对象
     * @return T
     * @author BruceZou
     * @date 2023/8/22 22:58
     */
    public static <T> T parseObject(String json, Class<T> clazz) {
        try {
            return getInstance().readValue(json, clazz);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("序列化为string失败");
        }
    }
}

