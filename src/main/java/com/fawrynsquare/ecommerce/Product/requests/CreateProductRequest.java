package com.fawrynsquare.ecommerce.Product.requests;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateProductRequest(
        @NotBlank(message = "Product name cannot be empty")
        String name,

        @NotBlank(message = "Product SKU cannot be empty")
        String sku,

        @NotBlank(message = "Product description cannot be empty")
        @Size(min = 1 , max = 200, message = "Product description must be between 1 and 200 characters")
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Product Price must be greater than zero")
        BigDecimal originalPrice,

        String imageURL,

        @PositiveOrZero(message = "Stock cannot be negative")
        int availableStock
) {
}
