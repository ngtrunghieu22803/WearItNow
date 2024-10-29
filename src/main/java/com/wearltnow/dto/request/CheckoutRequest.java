package com.wearltnow.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CheckoutRequest {
    private Long userId;
    private Long paymentMethodId;
    private List<CartItemRequest> items;
    private int serviceTypeId;
}
