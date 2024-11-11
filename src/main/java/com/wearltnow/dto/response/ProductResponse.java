package com.wearltnow.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductResponse {
    Long productId;
    String name;
    BigDecimal price;
    String image;
    String description;
    CategoryResponse category;

    List<ProductImageResponse> images;
    List<ProductInventoryResponse> inventories;
}
