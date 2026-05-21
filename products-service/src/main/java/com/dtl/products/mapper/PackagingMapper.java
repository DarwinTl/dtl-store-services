package com.dtl.products.mapper;


import com.dtl.products.dtos.PackagingRequest;
import com.dtl.products.dtos.PackagingResponse;
import com.dtl.products.model.PackagingType;

public class PackagingMapper {

    private PackagingMapper() {
    }


    public static PackagingResponse toResponse(PackagingType packagingType) {
        return new PackagingResponse(packagingType.getId(), packagingType.getName());
    }


    public static PackagingType toEntity(PackagingRequest request) {
        return PackagingType.builder()
                .name(normalize(request.name()))
                .build();
    }

    private static String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }

}
