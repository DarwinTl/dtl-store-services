package com.dtl.products.mapper;

import com.dtl.products.dtos.CategoryRequest;
import com.dtl.products.dtos.CategoryResponse;
import com.dtl.products.model.Category;


public class CategoryMapper {

    private CategoryMapper() {
    }

    public static CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName(), category.getDescription());
    }


    public static Category toCategory(CategoryRequest request) {
        return Category.builder()
                .name(normalize(request.getName()))
                .description(normalize(request.getDescription()))
                .build();
    }

    private static String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }
}
