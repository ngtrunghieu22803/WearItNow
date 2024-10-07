package com.wearltnow.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductCreationRequest {
    String name;
    BigDecimal price;
    String description;
    Boolean isActive;
    Long categoryId;

    // Trường để upload ảnh chính cho sản phẩm
    MultipartFile image;

    // Danh sách các URL hoặc tệp hình ảnh phụ
    // private List<String> images;
}
