package com.jadp1994.inventoryapi.dto.product;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Setter
@Getter
public class ProductPatchRequest {

    @Size(max = 30, message = "Product name cannot exceed 30 characters")
    private String name;

    @Size(max = 100, message = "Product description cannot exceed 100 characters")
    private String description;

    @DecimalMin(value = "0.01", message = "Product price must be greater than zero")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @PositiveOrZero(message = "Product stock cannot be negative")
    private Integer stock;

    @Positive(message = "Category ID must be positive")
    private Long categoryId;
}
