package com.dtl.products.mapper;


import com.dtl.products.dtos.ProductRequest;
import com.dtl.products.dtos.ProductResponse;
import com.dtl.products.exceptions.EntityNotFoundException;
import com.dtl.products.model.Product;
import com.dtl.products.repository.BrandRepository;
import com.dtl.products.repository.CategoryRepository;
import com.dtl.products.repository.MeasurementUnitRepository;
import com.dtl.products.repository.PackagingTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    private final MeasurementUnitRepository unitRepository;
    private final PackagingTypeRepository packagingRepository;

    private static String formatDisplayName(Product p) {

        String formattedName = capitalize(p.getName());
        String brand = p.getBrand().getName().toUpperCase();
        String packaging = capitalize(p.getPackaging().getName());
        String content = p.getNetContent() + p.getUnit().getSymbol();

        return String.format("%s %s %s %s", formattedName, brand, packaging, content);
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return "";
        return Arrays.stream(str.split("\\s+"))
                .map(w -> w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }

    public Product toEntity(ProductRequest request) {

        Product product = new Product();

        product.setName(normalize(request.getName()));
        product.setDescription(normalize(request.getDescription()));
        product.setImageUrl(request.getImageUrl());

        product.setBrand(
                brandRepository.findById(request.getBrandId())
                        .orElseThrow(() -> new EntityNotFoundException("Brand not found"))
        );

        product.setCategory(
                categoryRepository.findById(request.getCategoryId())
                        .orElseThrow(() -> new EntityNotFoundException("Category not found"))
        );

        if (request.getUnitId() != null) {
            product.setUnit(
                    unitRepository.findById(request.getUnitId())
                            .orElseThrow(() -> new EntityNotFoundException("Unit not found"))
            );
        }

        if (request.getPackagingId() != null) {
            product.setPackaging(
                    packagingRepository.findById(request.getPackagingId())
                            .orElseThrow(() -> new EntityNotFoundException("Packaging not found"))
            );
        }

        product.setNetContent(request.getNetContent());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setIsWeighted(request.getIsWeighted());

        return product;
    }

    private String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }

    public ProductResponse toResponse(Product product) {

        return new ProductResponse(

                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getImageUrl(),

                product.getBrand().getName(),
                product.getCategory().getName(),

                product.getUnit() != null ? product.getUnit().getName() : null,
                product.getPackaging() != null ? product.getPackaging().getName() : null,

                product.getNetContent(),
                product.getPrice(),
                product.getStock(),

                product.getIsWeighted(),
                product.getStatus().name(),
                formatDisplayName(product)
        )
                ;
    }
}
