package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.CheckoutRequest;
import com.wearltnow.dto.response.CartItemResponse;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.service.CartService;
import com.wearltnow.service.OrderService;
import com.wearltnow.util.MessageUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderController {

    OrderService orderService;
    CartService cartService;
   MessageUtils messageUtils;

    @PostMapping
    public ApiResponse<OrderResponse> checkout(@RequestBody CheckoutRequest checkoutRequest) {
        List<CartItemResponse> cartItems = cartService.getCartItems(checkoutRequest.getUserId());
        if (cartItems.isEmpty()) {
            throw new AppException(ErrorCode.CART_EMPTY);
        }
        OrderResponse orderResponse = orderService.createOrder(checkoutRequest.getUserId(), checkoutRequest.getPaymentMethodId(), cartItems);
        return ApiResponse.<OrderResponse>builder()
                .result(orderResponse)
                .message(messageUtils.getAttributeMessage("checkout.success"))
                .build();
    }


    @GetMapping
    public ApiResponse<PageResponse<OrderResponse>> findAllOrders
            (@RequestParam(value = "page", required = false, defaultValue = "1") int page,
             @RequestParam(value = "size", required = false, defaultValue = "8") int size)  {
        return ApiResponse.<PageResponse<OrderResponse>>builder()
                .result(orderService.getAllOrders(page,size))
                .build();
    }

    @GetMapping("{userId}")
    public ApiResponse<PageResponse<OrderResponse>> findOrdersByUserId
            (@PathVariable Long userId,
             @RequestParam(value = "page", required = false, defaultValue = "1") int page,
             @RequestParam(value = "size", required = false, defaultValue = "8") int size)  {
        return ApiResponse.<PageResponse<OrderResponse>>builder()
                .result(orderService.findOrdersByUserId(userId, page,size))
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
