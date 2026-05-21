package com.dtl.products.service;

import com.dtl.products.dtos.CategoryRequest;
import com.dtl.products.dtos.CategoryResponse;

import java.util.List;

;

public interface CategoryService {

    List<CategoryResponse> findAll();

    CategoryResponse create(CategoryRequest request);

    CategoryResponse findById(Long id);

    void deleteById(Long id);

}
