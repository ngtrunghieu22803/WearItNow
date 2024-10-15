package com.wearltnow.dto.request;

import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
public class OrderDetailRequest {
//   @NotNull
    private Long productId;

  //  @NotNull
   // @Positive
    private Integer quantity;
}
