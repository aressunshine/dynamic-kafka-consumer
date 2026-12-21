package com.bruce.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @author BruceZou
 * @description 商品
 * @date 2023-08-24 13:44
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Goods {

    /**
     * 商品id
     */
    private String id;


    /**
     * 商品名
     */
    private String goodsName;

    /**
     * 价格
     */
    private BigDecimal price;
}
