package com.dtl.products.dtos;

import java.math.BigDecimal;

public record ProductResponse(

        Long id,
        String name,
        String description,
        String imageUrl,

        String brandName,
        String categoryName,
        String unitName,
        String packagingName,

        BigDecimal netContent,
        BigDecimal price,
        BigDecimal stock,

        Boolean isWeighted,
        String status,
        String displayName

) {
}
