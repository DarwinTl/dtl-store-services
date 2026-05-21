package com.dtl.products.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    @NotBlank
    private String name;

    private String description;
    private String imageUrl;

    @NotNull
    private Long brandId;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long unitId;

    @NotNull
    private Long packagingId;

    @NotNull
    @DecimalMin(value = "0.1")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal netContent;

    @NotNull
    @DecimalMin(value = "0.1")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal stock;

    @NotNull
    private Boolean isWeighted;
}
