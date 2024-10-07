package com.wearltnow.service;

import com.wearltnow.dto.request.CategoryCreationRequest;
import com.wearltnow.dto.response.CategoryResponse;
import com.wearltnow.dto.response.ProductResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.CategoryMapper;
import com.wearltnow.model.Category;
import com.wearltnow.repository.CategoryRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryService {
    CategoryRepository categoryRepository;
    CategoryMapper categoryMapper;

    public List<CategoryResponse> getAllCategories(){
        return categoryRepository.findAll().stream().map(categoryMapper::toCategoryResponse).toList();
    }

    public CategoryResponse createCategory(CategoryCreationRequest request) {
        Category category = categoryMapper.toCategory(request);
        if (request.getParentId() != null) {
            Category parentCategory = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOTFOUND));
            category.setParentCategory(parentCategory);
        }
        category = categoryRepository.save(category);
        log.info("Category created: {}", category.toString());
        return categoryMapper.toCategoryResponse(category);
    }

}
