package com.wearltnow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductCommentRequest {

    @NotNull
    private Long productId;
    @NotNull
    private Long userId;
    @NotBlank
    private String content;
    private Integer rate;
    private Long parentId; // id binh luan cha (neu co)

}
