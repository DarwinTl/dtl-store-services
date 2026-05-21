package com.dtl.products.service.imp;


import com.dtl.products.dtos.BrandRequest;
import com.dtl.products.dtos.BrandResponse;
import com.dtl.products.exceptions.DuplicatedEntityException;
import com.dtl.products.exceptions.EntityNotFoundException;
import com.dtl.products.mapper.BrandMapper;
import com.dtl.products.model.Brand;
import com.dtl.products.repository.BrandRepository;
import com.dtl.products.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandServiceImp implements BrandService {

    private final BrandRepository brandRepository;

    @Override
    public List<BrandResponse> findAll() {
        return brandRepository.findAll().stream().map(BrandMapper::toResponse).toList();
    }

    @Override
    public BrandResponse create(BrandRequest request) {
        if (brandRepository.findByNameIgnoreCase(request.getName()).isPresent()) {
            throw new DuplicatedEntityException("Brand with name " + request.getName() + " already exists");
        }
        Brand brand = brandRepository.save(BrandMapper.toBrand(request));
        return BrandMapper.toResponse(brand);
    }

    @Override
    public BrandResponse findById(Long id) {
        Brand brand = brandRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Brand with id " + id + " not found"));
        return BrandMapper.toResponse(brand);
    }

    @Override
    public void deleteById(Long id) {
        Brand brand = brandRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Brand with id " + id + " not found"));
        brandRepository.delete(brand);
    }
}
