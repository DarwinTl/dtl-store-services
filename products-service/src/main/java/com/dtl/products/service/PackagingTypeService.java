package com.dtl.products.service;


import com.dtl.products.dtos.PackagingRequest;
import com.dtl.products.dtos.PackagingResponse;

import java.util.List;

public interface PackagingTypeService {

    List<PackagingResponse> findAll();

    PackagingResponse create(PackagingRequest request);

    PackagingResponse findById(Long id);

    void deleteById(Long id);

}
