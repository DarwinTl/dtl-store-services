package com.dtl.products.service;


import com.dtl.products.dtos.BrandRequest;
import com.dtl.products.dtos.BrandResponse;

import java.util.List;

public interface BrandService {

    List<BrandResponse> findAll();

    BrandResponse create(BrandRequest request);

    BrandResponse findById(Long id);

    void deleteById(Long id);

}
