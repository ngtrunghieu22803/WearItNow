package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.ProductCreationRequest;
import com.wearltnow.dto.request.ProductUpdateRequest;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.dto.response.ProductSlugCategoryResponse;
import com.wearltnow.service.ProductService;
import com.wearltnow.util.MessageUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/products")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductController {
    ProductService productService;
    MessageUtils messageUtils;

    @GetMapping()
    ApiResponse<PageResponse<ProductResponse>> getAllProducts
            (@RequestParam(value = "page", required = false, defaultValue = "1") int page,
             @RequestParam(value = "size", required = false, defaultValue = "8") int size) {
        return ApiResponse.<PageResponse<ProductResponse>>builder()
                .result(productService.findAllByDeletedFalse(page,size))
                .build();
    }

    @GetMapping("/{slug}")
    ApiResponse<List<ProductSlugCategoryResponse>> getProductsByCategorySlug(@PathVariable String slug) {
        return ApiResponse.<List<ProductSlugCategoryResponse>>builder()
                .result(productService.getProductsByCategorySlug(slug))
                .build();
    }
    @GetMapping("/productdetail/{id}")
    public ApiResponse<ProductResponse> getOneProduct(@PathVariable("id") Long id, @ModelAttribute ProductUpdateRequest request) {
        ProductResponse getOneProduct = productService.getOneProduct(id);

        return ApiResponse.<ProductResponse>builder()
                .result(getOneProduct)
                .build();

    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<ProductResponse> createProduct(@ModelAttribute ProductCreationRequest request) {
        return ApiResponse.<ProductResponse>builder()
                .result(productService.createProduct(request))
                .message(messageUtils.getAttributeMessage("create.success"))
                .build();
    }

    @PutMapping("/{id}")
   public ApiResponse<ProductResponse> updateProduct(@PathVariable("id") Long id, @ModelAttribute ProductUpdateRequest request) {
        ProductResponse updateProduct = productService.updateProduct(id, request);

    return ApiResponse.<ProductResponse>builder()
            .result(updateProduct)
            .message(messageUtils.getAttributeMessage("update.success"))
            .build();

    }

    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return ApiResponse.<Void>builder()
                .build();
    }
}
