package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.request.CartItemRequest;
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
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    private final MessageUtils messageUtils;

    @PostMapping("/add")
    public ApiResponse<Void> addToCart(@RequestBody CartItemRequest cartItemRequest) {
        cartService.addToCart(cartItemRequest);
        return ApiResponse.<Void>builder()
                .message(messageUtils.getAttributeMessage("add-to-cart.success"))
                .build();
    }

    @GetMapping("/items/{userId}")
    public ApiResponse<List<CartItemResponse>> getCartItems(@PathVariable("userId") Long userId) {
        List<CartItemResponse> items = cartService.getCartItems(userId);
        return ApiResponse.<List<CartItemResponse>>builder()
                .result(items)
                .build();
    }

    // Bạn có thể bổ sung thêm các endpoint khác như lấy chi tiết đơn hàng, cập nhật đơn hàng, xóa đơn hàng v.v.
}
