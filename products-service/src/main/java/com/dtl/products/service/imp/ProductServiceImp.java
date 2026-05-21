package com.dtl.products.service.imp;


import com.dtl.products.dtos.ProductRequest;
import com.dtl.products.dtos.ProductResponse;
import com.dtl.products.exceptions.DuplicatedEntityException;
import com.dtl.products.exceptions.EntityNotFoundException;
import com.dtl.products.mapper.ProductMapper;
import com.dtl.products.model.Product;
import com.dtl.products.repository.ProductRepository;
import com.dtl.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(productMapper::toResponse).toList();
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        if (productRepository.findByNameIgnoreCase(request.getName()).isPresent()) {
            throw new DuplicatedEntityException("Product with name " + request.getName() + " already exists");
        }
        Product product = productMapper.toEntity(request);
        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Product not found"));
        return productMapper.toResponse(product);
    }

    @Override
    public void deleteById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Product not found"));
        productRepository.delete(product);
    }
}
