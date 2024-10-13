package com.wearltnow.controller;

import com.wearltnow.dto.request.CategoryCreationRequest;
import com.wearltnow.dto.response.ApiResponse;
import com.wearltnow.dto.response.CategoryResponse;
import com.wearltnow.model.Category;
import com.wearltnow.service.CategoryService;
import com.wearltnow.util.MessageUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryController {

    MessageUtils messageUtils;
    CategoryService categoryService;

    @GetMapping
    public ApiResponse<List<CategoryResponse>> getAllCategories(
            @RequestParam(defaultValue = "0") int page, // Default page is 0
            @RequestParam(defaultValue = "4") int size) { // Default size is 4
        Pageable pageable = PageRequest.of(page, size);

        // Lấy Page<CategoryResponse> từ service
        Page<CategoryResponse> categoryPage = categoryService.getAllCategories(pageable);

        // Chuyển đổi Page<CategoryResponse> sang List<CategoryResponse>
        List<CategoryResponse> categories = categoryPage.getContent(); // Lấy danh sách nội dung

        // Tạo ApiResponse với thông tin chi tiết
        return ApiResponse.<List<CategoryResponse>>builder()
                .code(1000) // Thêm mã phản hồi
                .result(categories)
                .totalElements(categoryPage.getTotalElements()) // Tổng số phần tử
                .currentPage(categoryPage.getNumber()) // Trang hiện tại
                .totalPages(categoryPage.getTotalPages()) // Tổng số trang
                .build();
    }

    @PostMapping
    public ApiResponse<CategoryResponse> createCategory(@RequestBody CategoryCreationRequest request) {
        return ApiResponse.<CategoryResponse>builder()
                .message(messageUtils.getAttributeMessage("create.success"))
                .result(categoryService.createCategory(request))
                .build();
    }

    @PutMapping("/{categoryId}")
    public ApiResponse<CategoryResponse> updateCategory(@PathVariable Long categoryId,
            @ModelAttribute CategoryCreationRequest request) {
        CategoryResponse categoryResponse = categoryService.updateCategory(categoryId, request);
        return ApiResponse.<CategoryResponse>builder()
                .message(messageUtils.getAttributeMessage("update.success"))
                .result(categoryResponse)
                .build();
    }

    @GetMapping("/{slug}")
    public ApiResponse<List<CategoryResponse>> getSlugCategories(
            @PathVariable String slug,
            @RequestParam(defaultValue = "0") int page, // Default page is 0
            @RequestParam(defaultValue = "4") int size) { // Default size is 4
        Pageable pageable = PageRequest.of(page, size);

        // Lấy Page<CategoryResponse> từ service
        Page<CategoryResponse> categoryPage = categoryService.getSlugCategories(pageable,slug);

        // Chuyển đổi Page<CategoryResponse> sang List<CategoryResponse>
        List<CategoryResponse> categories = categoryPage.getContent(); // Lấy danh sách nội dung

        // Tạo ApiResponse với thông tin chi tiết
        return ApiResponse.<List<CategoryResponse>>builder()
                .code(1000) // Thêm mã phản hồi
                .result(categories)
                .totalElements(categoryPage.getTotalElements()) // Tổng số phần tử
                .currentPage(categoryPage.getNumber()) // Trang hiện tại
                .totalPages(categoryPage.getTotalPages()) // Tổng số trang
                .build();
    }
}
