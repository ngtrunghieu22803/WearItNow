package com.wearltnow.controller;

import com.wearltnow.constant.PaymentStatus;
import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.request.PaymentRequest;
import com.wearltnow.dto.response.PaymentResponse;
import com.wearltnow.dto.response.PaymentStatusResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.model.PaymentTypes;
import com.wearltnow.service.PaymentService;
import com.wearltnow.util.MessageUtils;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final MessageUtils messageUtils;

    @PostMapping("/createQR")
    public ApiResponse<PaymentResponse> createPayment(@RequestBody PaymentRequest paymentRequest) {
        PaymentResponse response = paymentService.createPayment(paymentRequest);
        System.out.println("Payment created with ID: " + response.getPaymentId());
        paymentService.startPaymentCheck(response.getPaymentId());
        return ApiResponse.<PaymentResponse>builder()
                .message("Tao QR thanh cong")
                .result(response)
                .build();
    }

    @GetMapping("/{paymentId}/status")
    public ResponseEntity<PaymentStatusResponse> checkPaymentStatus(@PathVariable Long paymentId) {
        try {
            PaymentStatusResponse statusResponse = paymentService.getPaymentStatus(paymentId);
            LocalDateTime paymentTime = statusResponse.getPaymentTime() != null ? statusResponse.getPaymentTime() : null;

            // Truyền đủ 4 tham số vào PaymentStatusResponse
            return ResponseEntity.ok(new PaymentStatusResponse(
                    statusResponse.getPaymentStatus(),
                    statusResponse.getCountdownTime(),
                    statusResponse.getCreatedAt(),
                    paymentTime  // Thêm thời gian thanh toán (hoặc null)
            ));
        } catch (AppException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new PaymentStatusResponse(PaymentStatus.UNPAID, e.getMessage(), LocalDateTime.now(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new PaymentStatusResponse(PaymentStatus.UNPAID, "Error occurred while checking payment status", LocalDateTime.now(), null));
        }
    }

    @GetMapping("/payment-types")
    public ApiResponse<List<PaymentTypes>> getAllPaymentTypes() {
        return ApiResponse.<List<PaymentTypes>>builder()
                .result(paymentService.getPaymentTypes())
                .build();
    }
}
