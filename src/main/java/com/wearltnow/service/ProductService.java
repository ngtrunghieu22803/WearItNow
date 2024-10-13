package com.wearltnow.service;

import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.ProductMapper;
import com.wearltnow.model.Category;
import com.wearltnow.model.Product;
import com.wearltnow.repository.CategoryRepository;
import com.wearltnow.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductService {
    CloudinaryService cloudinaryService;
    ProductMapper productMapper;
    ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public PageResponse<ProductResponse> getAllProducts(int page, int size){
        Sort sort = Sort.by(Sort.Direction.ASC, "productId");
        Pageable pageable = PageRequest.of(page - 1, size, sort);

        var pageData = productRepository.findAll(pageable);
       return PageResponse.<ProductResponse>builder()
               .currentPage(page)
               .pageSize(pageData.getSize())
               .totalPages(pageData.getTotalPages())
               .totalElements(pageData.getTotalElements())
               .data(pageData.getContent().stream().map(productMapper::toProductResponse).toList())
               .build();
    }

    public List<ProductResponse> getProductsByCategorySlug(String slug){
        return productRepository.findByCategorySlug(slug).stream().map(productMapper::toProductResponse).toList();
    }

    public ProductResponse createProduct(ProductCreationRequest request) {
        Product product = productMapper.toProduct(request);

        // Kiểm tra nếu category không tồn tại
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOTFOUND));
        product.setCategory(category);


        MultipartFile imageFile = request.getImage();
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String imageUrl = cloudinaryService.uploadImage(imageFile);
                product.setImage(imageUrl);
            } catch (Exception e) {
                throw new AppException(ErrorCode.IMAGE_UPLOAD_FAILED);
            }
        } else {
           product.setImage(null);
        }

        // Lưu sản phẩm vào cơ sở dữ liệu
        product = productRepository.save(product);
        return productMapper.toProductResponse(product);
    }

}
