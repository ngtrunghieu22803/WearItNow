package com.wearltnow.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CartItemRequest {
    private Long userId;
    private Long productId;
    private int quantity;
}
