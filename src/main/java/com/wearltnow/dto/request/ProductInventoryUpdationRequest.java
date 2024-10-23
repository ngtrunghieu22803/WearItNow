package com.wearltnow.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInventoryUpdationRequest {
    private String color;
    private String size;
    private Integer quantity;
}