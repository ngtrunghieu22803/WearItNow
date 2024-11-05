package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.model.CartItem;
import com.wearltnow.service.CartService;
import com.wearltnow.util.MessageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v0/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final MessageUtils messageUtils;

    @PostMapping("/save")
    public ApiResponse<Void> saveCart(
            @RequestParam Long userId,
            @RequestBody List<CartItem> cartItems) {
        try {
            cartService.addToCart(userId, cartItems);
            return ApiResponse.<Void>builder()
                    .message(messageUtils.getAttributeMessage("add-to-cart.success"))
                    .build();
        } catch (Exception e) {
            return ApiResponse.<Void>builder()
                    .message(e.getMessage())
                    .build();
        }
    }
}
