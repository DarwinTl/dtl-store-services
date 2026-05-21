package com.dtl.products.service;


import com.dtl.products.dtos.MeasurementUnitRequest;
import com.dtl.products.dtos.MeasurementUnitResponse;

import java.util.List;

public interface MeasurementUnitService {

    List<MeasurementUnitResponse> findAll();

    MeasurementUnitResponse create(MeasurementUnitRequest request);

    MeasurementUnitResponse findById(Long id);

    void deleteById(Long id);
}
