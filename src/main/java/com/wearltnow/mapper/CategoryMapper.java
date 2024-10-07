package com.wearltnow.mapper;

import com.wearltnow.dto.request.CategoryCreationRequest;
import com.wearltnow.dto.response.CategoryResponse;
import com.wearltnow.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toCategory(CategoryCreationRequest request);

    @Mapping(source = "parentCategory.categoryId", target = "parentId")
    @Mapping(target = "subCategories", expression = "java(mapSubCategories(category.getSubCategories()))")
    CategoryResponse toCategoryResponse(Category category);

    default List<CategoryResponse> mapSubCategories(List<Category> subCategories) {
        return subCategories.stream()
                .map(this::toCategoryResponse)
                .collect(Collectors.toList());
    }
}
