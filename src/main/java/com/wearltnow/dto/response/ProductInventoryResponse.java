package com.wearltnow.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductInventoryResponse {
    Long productInventoryId;
    String color;
    String size;
    Integer quantity;
}
