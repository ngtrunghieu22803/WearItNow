package com.wearltnow.mapper;

import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "image", ignore = true)
    Product toProduct(ProductCreationRequest request);

    @Mapping(target = "categoryId", source = "category.categoryId")
    ProductResponse toProductResponse(Product product);
}
