package com.wearltnow.mapper;

import com.wearltnow.dto.response.ProductCommentResponse;
import com.wearltnow.dto.response.ProductFavoriteResponse;
import com.wearltnow.model.ProductComment;
import com.wearltnow.model.ProductFavorite;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductFavoriteMapper {


    ProductFavoriteResponse toResponse(ProductFavorite productComment);
}
