package com.wearltnow.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductResponse {
    private Long productId;
    private String name;
    private BigDecimal price;
    private String image;
    private String description;
    private Boolean isActive;
    private Long categoryId;
   // private List<String> images;
}
