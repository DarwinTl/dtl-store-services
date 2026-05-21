package com.dtl.products.service;


import com.dtl.products.dtos.ProductRequest;
import com.dtl.products.dtos.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAll();

    ProductResponse create(ProductRequest request);

    ProductResponse findById(Long id);

    void deleteById(Long id);
}
