package com.wearltnow.mapper;

import com.wearltnow.dto.request.product.ProductInventoryCreationRequest;
import com.wearltnow.dto.request.product.ProductInventoryUpdationRequest;
import com.wearltnow.dto.response.product.ProductInventoryResponse;
import com.wearltnow.model.ProductInventory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductInventoryMapper {
    ProductInventory toProductInventory(ProductInventoryCreationRequest request);
    @Mapping(source = "product.productId", target = "productId")
    ProductInventoryResponse toProductInventoryResponse(ProductInventory response);
    void updateProductInventory(@MappingTarget ProductInventory productInventory, ProductInventoryUpdationRequest request);
}
