package com.wearltnow.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GhnProduct {
    private String name;
    private String code;
    private int quantity;
    private int price;
}
