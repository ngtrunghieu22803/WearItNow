package com.wearltnow.service;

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

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll().stream().map(productMapper::toProductResponse).toList();
    }

    public ProductResponse createProduct(ProductCreationRequest request) {
        Product product = productMapper.toProduct(request);
        Category category   = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOTFOUND));
        product.setCategory(category);
        try {
            MultipartFile imageFile = request.getImage();
            String imageUrl = cloudinaryService.uploadImage(imageFile);
            product.setImage(imageUrl);
        } catch (Exception e) {
            throw new AppException(ErrorCode.IMAGE_UPLOAD_FAILED);
        }
        product = productRepository.save(product);
        return productMapper.toProductResponse(product);
    }
}
