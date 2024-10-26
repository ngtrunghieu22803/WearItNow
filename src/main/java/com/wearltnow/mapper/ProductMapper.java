package com.wearltnow.mapper;

import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.request.ProductUpdateRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.dto.response.ProductSlugCategoryResponse;
import com.wearltnow.model.Product;
import com.wearltnow.service.CloudinaryService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.springframework.web.multipart.MultipartFile;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "image", ignore = true) // Bỏ qua ảnh chính
    Product toProduct(ProductCreationRequest request);

    @Mapping(target = "categoryId", source = "category.categoryId")
    @Mapping(target = "images", source = "productImages")// Đảm bảo rằng thuộc tính này là hợp lệ
   // @Mapping(target = "subCategories", source = "category.subCategories")
    @Mapping(target = "inventories", source = "productInventories")
    ProductResponse toProductResponse(Product product);

    @Mapping(target = "category", source = "category")
    @Mapping(target = "inventories", source = "productInventories")
    ProductSlugCategoryResponse toProductSlugCategoryResponse(Product product);
    // Phương thức tùy chỉnh để ánh xạ MultipartFile thành String (URL ảnh)
    @Named("multipartFileToUrl")
    default String multipartFileToUrl(MultipartFile file, CloudinaryService cloudinaryService) {
        if (file != null && !file.isEmpty()) {
            return cloudinaryService.uploadImage(file);
        }
        return null;
    }

    // Phương thức cập nhật sản phẩm
    @Mapping(target = "image", ignore = true) // Bỏ qua ánh xạ ảnh chính
    void updateProduct(@MappingTarget Product product, ProductUpdateRequest request);
}
