package com.wearltnow.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryCreationRequest {
     @NotNull(message = "category-name.notnull")
     String name;
     MultipartFile image;
     String description;
     Boolean status;
     String slug;
     Long parentId;
     Long supplierId;
}
