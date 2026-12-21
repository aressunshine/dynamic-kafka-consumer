package com.bruce.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author BruceZou
 * @description person实体类
 * @date 2023-08-22 19:01
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person implements Serializable {
    private static final long serialVersionUID = 0L;

    /**
     * id
     */
    private String id;

    /**
     * 姓名
     */
    private String name;
}
