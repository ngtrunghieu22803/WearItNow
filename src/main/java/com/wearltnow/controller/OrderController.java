package com.wearltnow.controller;

import com.cloudinary.Api;
import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.request.OrderRequest;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    @Autowired
    OrderService orderService;

    @PostMapping
    public ApiResponse<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse = orderService.createOrder(orderRequest);
        return ApiResponse.<OrderResponse>builder()
                .result(orderResponse)
                .build();
    }

    @GetMapping
    public ApiResponse<List<OrderResponse>> findAllOrders() {
        List<OrderResponse> orders = orderService.findAllOrders();
        return ApiResponse.<List<OrderResponse>>builder()
                .result(orders)
                .build();
    }

    // Bạn có thể bổ sung thêm các endpoint khác như lấy chi tiết đơn hàng, cập nhật đơn hàng, xóa đơn hàng v.v.
}
