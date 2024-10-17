package com.wearltnow.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private String order_code;
    private Long userId;
    private Long paymentMethodId;
    private List<OrderDetailRequest> orderDetails;
}
