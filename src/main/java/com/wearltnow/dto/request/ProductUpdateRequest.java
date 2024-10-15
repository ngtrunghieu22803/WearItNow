package com.wearltnow.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductUpdateRequest {
    String name;
    String description;
    Double price;
    Long categoryId;

    // Ảnh chính
    MultipartFile image;

    // Danh sách ảnh phụ mới được upload
    List<MultipartFile> additionalImages;


}
