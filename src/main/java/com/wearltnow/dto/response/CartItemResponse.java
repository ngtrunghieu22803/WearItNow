package com.wearltnow.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CartItemResponse {
    private Long cartItemId;
    private Long productId;
    private int quantity;
    private String size;
    private String color;
    private String name;
    private double price;
    private String image;
}
