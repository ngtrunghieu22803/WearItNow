package com.wearltnow.mapper;

import com.wearltnow.dto.response.OrderDetailResponse;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.model.Order;
import com.wearltnow.model.OrderDetail;
import org.mapstruct.*;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface OrderMapper {

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "orderAmount", target = "totalAmount") // ánh xạ orderAmount thành totalAmount
    @Mapping(source = "status", target = "status")
    @Mapping(source = "orderDetails", target = "orderDetails")
    OrderResponse toOrderResponseDTO(Order order);

    @Mapping(source = "product.productId", target = "productId")
    @Mapping(source = "product.name", target = "name")
    @Mapping(source = "price", target = "price")
    @Mapping(source = "quantity", target = "quantity")
    OrderDetailResponse toOrderDetailResponse(OrderDetail orderDetail);


}
