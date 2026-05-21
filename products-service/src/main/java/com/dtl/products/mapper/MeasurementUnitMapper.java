package com.dtl.products.mapper;


import com.dtl.products.dtos.MeasurementUnitRequest;
import com.dtl.products.dtos.MeasurementUnitResponse;
import com.dtl.products.model.MeasurementUnit;

public class MeasurementUnitMapper {

    private MeasurementUnitMapper() {
    }

    public static MeasurementUnitResponse toResponse(MeasurementUnit unit) {
        return new MeasurementUnitResponse(unit.getId(), unit.getName(), unit.getSymbol());
    }

    public static MeasurementUnit toMeasurementUnit(MeasurementUnitRequest request) {
        return MeasurementUnit.builder()
                .name(normalize(request.getName()))
                .symbol(request.getSymbol())
                .build();
    }

    private static String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }

}
