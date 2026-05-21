package com.dtl.products.mapper;


import com.dtl.products.dtos.BrandRequest;
import com.dtl.products.dtos.BrandResponse;
import com.dtl.products.model.Brand;

public class BrandMapper {

    private BrandMapper() {

    }

    public static BrandResponse toResponse(Brand brand) {
        return new BrandResponse(brand.getId(), brand.getName(), brand.getDescription());
    }


    public static Brand toBrand(BrandRequest request) {
        return Brand.builder()
                .name(normalize(request.getName()))
                .description(normalize(request.getDescription()))
                .build();
    }

    private static String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }
}
