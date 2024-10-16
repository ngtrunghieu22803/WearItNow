package com.wearltnow.controller;

import com.cloudinary.Api;
import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.request.CheckoutRequest;
import com.wearltnow.dto.request.OrderRequest;
import com.wearltnow.dto.response.CartItemResponse;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.service.CartService;
import com.wearltnow.service.OrderService;
import com.wearltnow.util.MessageUtils;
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
    @Autowired
    private CartService cartService;
    @Autowired
    private MessageUtils messageUtils;

    @PostMapping
    public ApiResponse<OrderResponse> checkout(@RequestBody CheckoutRequest checkoutRequest) {
        List<CartItemResponse> cartItems = cartService.getCartItems(checkoutRequest.getUserId());
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }
        OrderResponse orderResponse = orderService.createOrder(checkoutRequest.getUserId(), checkoutRequest.getPaymentMethodId(), cartItems);
        return ApiResponse.<OrderResponse>builder()
                .result(orderResponse)
                .message(messageUtils.getAttributeMessage("checkout.success"))
                .build();
    }


    @GetMapping
    public ApiResponse<List<OrderResponse>> findAllOrders() {
        List<OrderResponse> orders = orderService.findAllOrders();
        return ApiResponse.<List<OrderResponse>>builder()
                .result(orders)
                .build();
    }

    @PostMapping("/{orderId}/confirm")
    public ApiResponse<OrderResponse> confirmOrder(@PathVariable Long orderId) {
        OrderResponse orderResponse = orderService.confirmOrder(orderId);
        return ApiResponse.<OrderResponse>builder()
                .result(orderResponse)
                .message(messageUtils.getAttributeMessage("confirm.success"))
                .build();
    }
}
