package org.example.ptit_cntt1_it211_session10_ex1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CartAddRequest(
        @NotBlank(message = "userId must not be blank")
        String userId,
        @NotBlank(message = "productId must not be blank")
        String productId,
        @NotNull(message = "quantity must not be null")
        @Min(value = 1, message = "quantity must be greater than 0")
        Integer quantity
) {
}
