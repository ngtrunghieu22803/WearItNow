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
    private String name;
    private String description;
    private Double price;
    private Long categoryId;

    // Ảnh chính
    private MultipartFile image;

    // Danh sách ảnh phụ mới được upload
    private List<MultipartFile> additionalImages;


}
