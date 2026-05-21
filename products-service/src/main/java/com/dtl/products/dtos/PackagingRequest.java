package com.dtl.products.dtos;

import jakarta.validation.constraints.NotBlank;

public record PackagingRequest(

        @NotBlank
        String name

) {
}
