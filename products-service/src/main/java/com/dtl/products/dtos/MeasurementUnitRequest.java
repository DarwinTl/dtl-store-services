package com.dtl.products.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MeasurementUnitRequest {

    @NotBlank
    String name;

    @NotBlank
    @Size(min = 1, max = 15)
    String symbol;
}
