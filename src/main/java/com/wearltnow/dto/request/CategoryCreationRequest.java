package com.wearltnow.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryCreationRequest {
    private String name;
    private String image;
    private String description;
    private Boolean status;
    private String slug;
    private Long parentId;  // ID của danh mục cha (nếu có)
}
