package com.wearltnow.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CartItemResponse {
    private Long userId;
    private Long productId;
    private int quantity;
    private String productName;
    private BigDecimal productPrice;
}
