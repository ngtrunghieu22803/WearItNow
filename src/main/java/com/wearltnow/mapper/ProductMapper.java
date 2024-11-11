package com.wearltnow.mapper;

import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.request.ProductUpdateRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.dto.response.ProductSlugCategoryResponse;
import com.wearltnow.model.Product;
import com.wearltnow.service.CloudinaryService;
import org.mapstruct.*;
import org.springframework.web.multipart.MultipartFile;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "image", ignore = true) // Bỏ qua ảnh chính
    Product toProduct(ProductCreationRequest request);

    @Mappings({
            @Mapping(target = "images", source = "productImages"),
            @Mapping(target = "inventories", source = "productInventories"),
            @Mapping(target = "category", source = "category")
    })
    ProductResponse toProductResponse(Product product);

    @Mapping(target = "category", source = "category")
    @Mapping(target = "inventories", source = "productInventories")
    ProductSlugCategoryResponse toProductSlugCategoryResponse(Product product);
    // Phương thức cập nhật sản phẩm
    @Mapping(target = "image", ignore = true) // Bỏ qua ánh xạ ảnh chính
    void updateProduct(@MappingTarget Product product, ProductUpdateRequest request);
}
