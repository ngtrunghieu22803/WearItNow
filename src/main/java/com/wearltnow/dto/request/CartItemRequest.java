package com.wearltnow.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CartItemRequest {
    private Long productId;
    private String color;
    private String size;
    private Integer quantity;
}
