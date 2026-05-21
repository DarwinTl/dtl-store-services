package com.dtl.carts.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemRequest {

    @NotNull
    private Long productId;

    @NotNull
    @DecimalMin(value = "0.1")
    private BigDecimal quantity;
}
