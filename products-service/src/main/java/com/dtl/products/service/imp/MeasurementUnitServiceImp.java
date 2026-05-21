package com.dtl.products.service.imp;


import com.dtl.products.dtos.MeasurementUnitRequest;
import com.dtl.products.dtos.MeasurementUnitResponse;
import com.dtl.products.exceptions.DuplicatedEntityException;
import com.dtl.products.exceptions.EntityNotFoundException;
import com.dtl.products.mapper.MeasurementUnitMapper;
import com.dtl.products.model.MeasurementUnit;
import com.dtl.products.repository.MeasurementUnitRepository;
import com.dtl.products.service.MeasurementUnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MeasurementUnitServiceImp implements MeasurementUnitService {

    private final MeasurementUnitRepository measurementUnitRepository;

    @Override
    public List<MeasurementUnitResponse> findAll() {
        return measurementUnitRepository.findAll().stream().map(MeasurementUnitMapper::toResponse).toList();
    }

    @Override
    public MeasurementUnitResponse create(MeasurementUnitRequest request) {
        if (measurementUnitRepository.findByNameIgnoreCase(request.getName()).isPresent()) {
            throw new DuplicatedEntityException("Measurement Unit with name " + request.getName() + " already exists");
        }
        MeasurementUnit unit = measurementUnitRepository.save(MeasurementUnitMapper.toMeasurementUnit(request));
        return MeasurementUnitMapper.toResponse(unit);
    }

    @Override
    public MeasurementUnitResponse findById(Long id) {
        MeasurementUnit unit = measurementUnitRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Measurement Unit with id " + id + " not found"));
        return MeasurementUnitMapper.toResponse(unit);
    }

    @Override
    public void deleteById(Long id) {
        MeasurementUnit unit = measurementUnitRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Measurement Unit with id " + id + " not found"));
        measurementUnitRepository.delete(unit);
    }
}
