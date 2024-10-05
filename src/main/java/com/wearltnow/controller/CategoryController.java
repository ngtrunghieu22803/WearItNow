package com.wearltnow.controller;

import com.wearltnow.dto.request.CategoryCreationRequest;
import com.wearltnow.dto.request.CategoryCreationRequest;
import com.wearltnow.dto.response.ApiResponse;
import com.wearltnow.dto.response.CategoryResponse;
import com.wearltnow.model.Category;
import com.wearltnow.service.CategoryService;
import com.wearltnow.util.MessageUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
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
    public ApiResponse<List<CategoryResponse>> getAllCategories() {
       return ApiResponse.<List<CategoryResponse>>builder()
               .result(categoryService.getAllCategories())
               .build();

    }

    @PostMapping
    public ApiResponse<CategoryResponse> createCategory(@RequestBody CategoryCreationRequest request) {
        return ApiResponse.<CategoryResponse>builder()
                .message(messageUtils.getAttributeMessage("create.success"))
                .result(categoryService.createCategory(request))
                .build();
    }

}
