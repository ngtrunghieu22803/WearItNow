package com.wearltnow.service;

import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.request.ProductUpdateRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.ProductMapper;
import com.wearltnow.model.Category;
import com.wearltnow.model.Product;
import com.wearltnow.model.ProductImage;
import com.wearltnow.repository.CategoryRepository;
import com.wearltnow.repository.ProductImageRepository;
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

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductService {
    CloudinaryService cloudinaryService;
    ProductMapper productMapper;
    ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductImageRepository productImageRepository;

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
                    newProductImage.setIsMainImage(false); // Thiết lập giá trị mặc định cho ảnh phụ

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
            //danh sách ảnh từ cơ sở dữ liệu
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
                    // Upload ảnh mới lên Cloudinary và lấy URL
                    String imageUrl = cloudinaryService.uploadImage(imageFile);

                    // Tạo mới đối tượng ProductImage và lưu vào cơ sở dữ liệu
                    ProductImage newProductImage = new ProductImage();
                    newProductImage.setImageUrl(imageUrl);
                    newProductImage.setProduct(product);
                    newProductImage.setIsMainImage(false); // Thiết lập giá trị mặc định cho ảnh phụ

                    // Lưu ảnh mới vào cơ sở dữ liệu
                    productImageRepository.save(newProductImage);
                    newProductImages.add(newProductImage); // Thêm ảnh mới vào danh sách
                } catch (Exception e) {
                    throw new AppException(ErrorCode.IMAGE_UPLOAD_FAILED); // Xử lý lỗi khi upload ảnh
                }
            }
            product.setProductImages(newProductImages);
        }

        // Lưu sản phẩm sau khi cập nhật
        product = productRepository.save(product);
        return productMapper.toProductResponse(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id); // Gọi phương thức xóa
    }

}

