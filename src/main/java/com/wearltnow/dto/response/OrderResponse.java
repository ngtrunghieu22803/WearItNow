package com.wearltnow.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
    private Long orderId;
    private Long userId;
    private String order_code;
    private BigDecimal totalOrder;
    private BigDecimal discount_amount;
    private BigDecimal shippingFee;
    private BigDecimal totalAmount;
    private String status;
    private String expected_delivery_time;
    private List<OrderDetailResponse> orderDetails;
}
