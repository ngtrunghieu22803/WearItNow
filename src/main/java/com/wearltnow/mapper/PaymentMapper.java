package com.wearltnow.mapper;

import com.wearltnow.dto.request.PaymentRequest;
import com.wearltnow.dto.response.PaymentResponse;
import com.wearltnow.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    // Phương thức ánh xạ từ PaymentRequest sang Payment
    Payment toPayment(PaymentRequest paymentRequest);
    // Nếu bạn cần ánh xạ ngược lại
    PaymentRequest toPaymentRequest(Payment payment);
}