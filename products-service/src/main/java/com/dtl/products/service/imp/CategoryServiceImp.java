package com.dtl.products.service.imp;


import com.dtl.products.dtos.CategoryRequest;
import com.dtl.products.dtos.CategoryResponse;
import com.dtl.products.exceptions.DuplicatedEntityException;
import com.dtl.products.exceptions.EntityNotFoundException;
import com.dtl.products.mapper.CategoryMapper;
import com.dtl.products.model.Category;
import com.dtl.products.repository.CategoryRepository;
import com.dtl.products.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll().stream().map(CategoryMapper::toResponse).toList();
    }

    @Override
    public CategoryResponse create(CategoryRequest request) {
        if (categoryRepository.findByNameIgnoreCase(request.getName()).isPresent()) {
            throw new DuplicatedEntityException("Category with name " + request.getName() + " already exists");
        }
        Category category = categoryRepository.save(CategoryMapper.toCategory(request));
        return CategoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponse findById(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Category not found"));
        return CategoryMapper.toResponse(category);
    }

    @Override
    public void deleteById(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }
}
