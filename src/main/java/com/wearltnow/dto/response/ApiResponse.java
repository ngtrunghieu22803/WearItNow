package com.wearltnow.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiResponse <T>{
    @Builder.Default
    int code = 1000;
    String message;
    T result;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT) // Không hiển thị nếu giá trị là 0
    long totalElements;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT) // Không hiển thị nếu giá trị là 0
    int currentPage;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT) // Không hiển thị nếu giá trị là 0
    int totalPages;

    Object errors;
}
