package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.AddressRequest;
import com.wearltnow.dto.request.CartItemRequest;
import com.wearltnow.dto.request.CheckoutDto;
import com.wearltnow.dto.request.CheckoutRequest;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.service.OrderService;
import com.wearltnow.util.MessageUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderController {

    OrderService orderService;
   MessageUtils messageUtils;

        @PostMapping
        public ApiResponse<OrderResponse> checkout(@RequestBody CheckoutDto checkoutDto) {
            // Lấy thông tin từ lớp DTO
            CheckoutRequest checkoutRequest = checkoutDto.getCheckoutRequest();
            AddressRequest addressRequest = checkoutDto.getAddressRequest();

            // Gọi phương thức createOrder với thông tin địa chỉ và các thông tin khác
            OrderResponse orderResponse = orderService.createOrder(checkoutRequest,
                    addressRequest);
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
