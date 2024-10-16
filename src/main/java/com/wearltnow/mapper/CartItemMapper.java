package com.wearltnow.mapper;

import com.wearltnow.dto.request.CartItemRequest;
import com.wearltnow.dto.response.CartItemResponse;
import com.wearltnow.model.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
@Mapper(componentModel = "spring")
public interface CartItemMapper {

    CartItemMapper INSTANCE = Mappers.getMapper(CartItemMapper.class);

    @Mapping(target = "productId", source = "request.productId")
    @Mapping(target = "quantity", source = "request.quantity")
    @Mapping(target = "userId", source = "request.userId") // Ánh xạ userId từ request
    CartItem toEntity(CartItemRequest request);

    @Mapping(target = "userId", source = "cartItem.userId") // Ánh xạ userId từ cartItem.user
    @Mapping(target = "productId", source = "cartItem.productId")
    @Mapping(target = "quantity", source = "cartItem.quantity")
    @Mapping(target = "productName", source = "cartItem.product.name") // Lấy productName từ product
    @Mapping(target = "productPrice", source = "cartItem.product.price") // Lấy productPrice từ product
    CartItemResponse toResponse(CartItem cartItem);


}

