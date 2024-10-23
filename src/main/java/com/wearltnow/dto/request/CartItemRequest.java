package com.wearltnow.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CartItemRequest {
    private Long productId; // ID của sản phẩm
    private String name; // Tên sản phẩm
    private double price; // Giá sản phẩm
    private String image; // Hình ảnh sản phẩm
    private Integer quantity;
}
