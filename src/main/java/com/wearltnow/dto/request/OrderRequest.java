package com.wearltnow.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private Long userId;
    private Long paymentMethodId;
    private List<OrderDetailRequest> orderDetails;
}
