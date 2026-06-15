package com.susmitha.ecommerce.dto;

import jakarta.validation.constraints.*;

public record OrderRequest(
        @NotBlank String customerName,
        @Email String customerEmail,
        @NotNull Long productId,
        @Positive Integer quantity
) {}
