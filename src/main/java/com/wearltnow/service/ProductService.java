package com.wearltnow.service;

import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.request.ProductUpdateRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.dto.response.ProductSlugCategoryResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.ProductMapper;
import com.wearltnow.model.Category;
import com.wearltnow.model.Product;
import com.wearltnow.model.ProductImage;
import com.wearltnow.repository.CategoryRepository;
import com.wearltnow.repository.ProductImageRepository;
import com.wearltnow.repository.ProductRepository;
import com.wearltnow.service.base.BaseRedisService;
import com.wearltnow.service.base.BaseRedisServiceImpl;
import com.wearltnow.specification.ProductSpecification;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductService {
    CloudinaryService cloudinaryService;
    ProductMapper productMapper;
    ProductRepository productRepository;
    CategoryRepository categoryRepository;
    ProductImageRepository productImageRepository;
    BaseRedisServiceImpl<String, String, PageResponse<ProductResponse>> redisService;

    public PageResponse<ProductResponse> findAllByDeletedFalse(
            int page, int size, String productName, String category,
            Double minPrice, Double maxPrice, LocalDate createdFrom, LocalDate createdTo,
            String productSize, String color) {

        // Construct a unique cache key based on the parameters
        String cacheKey = buildCacheKey(page, size, productName, category, minPrice, maxPrice, createdFrom, createdTo, productSize, color);

        // Try to retrieve from cache
        PageResponse<ProductResponse> cachedResponse = redisService.get(cacheKey);
        if (cachedResponse != null) {
            return cachedResponse; // Return cached result if available
        }

        // Continue with fetching from the database if cache is empty
        Sort sort = Sort.by(Sort.Direction.ASC, "productId");
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        Specification<Product> specification = Specification.where(ProductSpecification.isNotDeleted());

        if (productName != null) {
            specification = specification.and(ProductSpecification.hasName(productName));
        }
        if (category != null) {
            try {
                Long categoryId = Long.parseLong(category);
                specification = specification.and(ProductSpecification.inCategory(categoryId));
            } catch (NumberFormatException e) {
                // Handle exception as needed
            }
        }
        if (color != null) {
            specification = specification.and(ProductSpecification.hasColor(color));
        }
        if (productSize != null) {
            specification = specification.and(ProductSpecification.hasSize(productSize));
        }
        if (minPrice != null) {
            specification = specification.and(ProductSpecification.priceGreaterThanOrEqualTo(minPrice));
        }
        if (maxPrice != null) {
            specification = specification.and(ProductSpecification.priceLessThanOrEqualTo(maxPrice));
        }
        if (createdFrom != null && createdTo != null) {
            specification = specification.and(ProductSpecification.createdDateBetween(createdFrom, createdTo));
        }

        Page<Product> pageData = productRepository.findAll(specification, pageable);
        PageResponse<ProductResponse> response = PageResponse.<ProductResponse>builder()
                .currentPage(page)
                .pageSize(pageData.getSize())
                .totalPages(pageData.getTotalPages())
                .totalElements(pageData.getTotalElements())
                .data(pageData.getContent().stream().map(productMapper::toProductResponse).toList())
                .build();

        // Store the result in cache
        redisService.set(cacheKey, response);
        return response;
    }

    private String buildCacheKey(int page, int size, String productName, String category,
                                 Double minPrice, Double maxPrice, LocalDate createdFrom, LocalDate createdTo,
                                 String productSize, String color) {
        return String.format("products:page=%d:size=%d:name=%s:category=%s:minPrice=%s:maxPrice=%s:createdFrom=%s:createdTo=%s:size=%s:color=%s",
                page, size, productName, category, minPrice, maxPrice, createdFrom, createdTo, productSize, color);
    }

    public List<ProductSlugCategoryResponse> getProductsByCategorySlug(String slug){
        return productRepository.findByCategorySlug(slug).stream().map(productMapper::toProductSlugCategoryResponse).toList();
    }
    public ProductResponse getOneProduct(Long id)  {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOTFOUND));
        return productMapper.toProductResponse(product);
    }
    public ProductResponse createProduct(ProductCreationRequest request) {
        // Chuyển đổi yêu cầu thành đối tượng Product
        Product product = productMapper.toProduct(request);

        // Kiểm tra nếu category không tồn tại
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOTFOUND));
        product.setCategory(category);

        // Upload ảnh chính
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

        // Lưu sản phẩm vào cơ sở dữ liệu để có ID cho các hình ảnh phụ
        product = productRepository.save(product);

        // Xử lý ảnh phụ nếu có
        List<MultipartFile> additionalImages = request.getAdditionalImages(); // Giả sử bạn đã thêm trường này trong ProductCreationRequest
        List<ProductImage> newProductImages = new ArrayList<>(); // Danh sách lưu ảnh phụ mới

        if (additionalImages != null && !additionalImages.isEmpty()) {
            for (MultipartFile additionalImage : additionalImages) {
                try {
                    // Upload ảnh phụ lên Cloudinary và lấy URL
                    String imageUrl = cloudinaryService.uploadImage(additionalImage);

                    // Tạo mới đối tượng ProductImage và thiết lập sản phẩm
                    ProductImage newProductImage = new ProductImage();
                    newProductImage.setImageUrl(imageUrl);
                    newProductImage.setProduct(product); // Gán sản phẩm đã lưu

                    // Lưu ảnh mới vào cơ sở dữ liệu
                    productImageRepository.save(newProductImage);
                    newProductImages.add(newProductImage); // Thêm ảnh mới vào danh sách
                } catch (Exception e) {
                    System.out.println("Error uploading image: " + e.getMessage());
                    throw new AppException(ErrorCode.IMAGE_UPLOAD_FAILED); // Xử lý lỗi khi upload ảnh
                }
            }
        }

        // Gán danh sách ảnh phụ vào sản phẩm
        product.setProductImages(newProductImages);

        // Lưu sản phẩm một lần nữa nếu cần thiết
        product = productRepository.save(product);

        return productMapper.toProductResponse(product);
    }



    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOTFOUND));

        // Cập nhật các thông tin khác của sản phẩm từ request
        productMapper.updateProduct(product, request);

        // Xử lý ảnh chính nếu có
        MultipartFile newMainImage = request.getImage();
        if (newMainImage != null && !newMainImage.isEmpty()) {
            try {
                String newImageUrl = cloudinaryService.uploadImage(newMainImage);
                product.setImage(newImageUrl); // Cập nhật URL ảnh mới
            } catch (Exception e) {
                throw new AppException(ErrorCode.IMAGE_UPLOAD_FAILED);
            }
        }

        // Xử lý ảnh phụ (nếu có)
        List<MultipartFile> newAdditionalImages = request.getAdditionalImages();
        if (newAdditionalImages != null && !newAdditionalImages.isEmpty()) {
            // danh sách ảnh từ cơ sở dữ liệu
            List<ProductImage> currentImages = productImageRepository.findByProductId(product.getProductId());

            for (ProductImage currentImage : currentImages) {
                try {
                    // xóa ảnh bien khỏi cơ sở dữ liệu
                    productImageRepository.delete(currentImage);
                } catch (Exception e) {
                    throw new AppException(ErrorCode.IMAGE_DELETE_FAILED); // Xử lý lỗi khi xóa ảnh
                }
            }
            List<ProductImage> newProductImages = new ArrayList<>();
            for (MultipartFile imageFile : newAdditionalImages) {
                try {
                    String imageUrl = cloudinaryService.uploadImage(imageFile);
                    ProductImage newProductImage = new ProductImage();
                    newProductImage.setImageUrl(imageUrl);
                    newProductImage.setProduct(product);

                    productImageRepository.save(newProductImage);
                    newProductImages.add(newProductImage);
                } catch (Exception e) {
                    throw new AppException(ErrorCode.IMAGE_UPLOAD_FAILED); // Xử lý lỗi khi upload ảnh
                }
            }
            product.setProductImages(newProductImages);
        }
        product.setCategory(categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOTFOUND)));
        // Lưu sản phẩm sau khi cập nhật
        product = productRepository.save(product);
        return productMapper.toProductResponse(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id); // Gọi phương thức xóa
    }

}

