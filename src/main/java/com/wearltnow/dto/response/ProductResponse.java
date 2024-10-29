package com.wearltnow.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductResponse {
    Long productId;
    String name;
    BigDecimal price;
    String image;
    String description;
    Long categoryId;

    List<ProductImageResponse> images;
    List<ProductInventoryResponse> inventories;
}
