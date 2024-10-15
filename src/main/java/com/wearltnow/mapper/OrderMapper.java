package com.wearltnow.mapper;

import com.wearltnow.dto.request.OrderDetailRequest;
import com.wearltnow.dto.request.OrderRequest;
import com.wearltnow.dto.response.OrderDetailResponse;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.model.Order;
import com.wearltnow.model.OrderDetail;
import com.wearltnow.model.Product;
import com.wearltnow.model.User;
import com.wearltnow.repository.ProductRepository;
import org.mapstruct.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface OrderMapper {

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "orderAmount", target = "totalAmount") // ánh xạ orderAmount thành totalAmount
    @Mapping(source = "status", target = "status")
    OrderResponse toOrderResponseDTO(Order order);

    @Mapping(source = "product.productId", target = "productId")
    @Mapping(source = "product.name", target = "name") // Thêm ánh xạ cho productName
    @Mapping(source = "price", target = "price")
    @Mapping(source = "quantity", target = "quantity")
    OrderDetailResponse toOrderDetailResponse(OrderDetail orderDetail);

    default List<OrderDetail> mapOrderDetailRequestsToEntities(List<OrderDetailRequest> orderDetailRequests, ProductRepository productRepository) {
        return orderDetailRequests.stream().map(detailRequest -> {
            Product product = productRepository.findById(detailRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            return OrderDetail.builder()
                    .product(product)
                    .price(BigDecimal.valueOf(product.getPrice()))
                    .quantity(detailRequest.getQuantity())
                    .build();
        }).collect(Collectors.toList());
    }

    default List<OrderDetailResponse> mapOrderDetailsToResponses(List<OrderDetail> orderDetails) {
        return orderDetails.stream()
                .map(this::toOrderDetailResponse)
                .collect(Collectors.toList());
    }

    default Order mapToEntity(OrderRequest orderRequest, User user) {
        Order order = Order.builder()
                .user(user)
                .build();

        return order;
    }

}
