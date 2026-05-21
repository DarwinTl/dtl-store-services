package com.dtl.products.service.imp;


import com.dtl.products.dtos.PackagingRequest;
import com.dtl.products.dtos.PackagingResponse;
import com.dtl.products.exceptions.EntityNotFoundException;
import com.dtl.products.mapper.PackagingMapper;
import com.dtl.products.model.PackagingType;
import com.dtl.products.repository.PackagingTypeRepository;
import com.dtl.products.service.PackagingTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PackagingTypeServiceImp implements PackagingTypeService {

    private final PackagingTypeRepository packagingTypeRepository;

    @Override
    public List<PackagingResponse> findAll() {
        return packagingTypeRepository.findAll().stream().map(PackagingMapper::toResponse).toList();
    }

    @Override
    public PackagingResponse create(PackagingRequest request) {
        PackagingType response = packagingTypeRepository.save(PackagingMapper.toEntity(request));
        return PackagingMapper.toResponse(response);
    }

    @Override
    public PackagingResponse findById(Long id) {
        PackagingType type = packagingTypeRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("PackagingType not found"));
        return PackagingMapper.toResponse(type);
    }

    @Override
    public void deleteById(Long id) {
        PackagingType type = packagingTypeRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("PackagingType not found"));
        packagingTypeRepository.delete(type);
    }
}
