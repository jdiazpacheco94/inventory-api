package com.jadp1994.inventoryapi.dto.product;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    @Size(max = 30, message = "Product name cannot exceed 30 characters")
    private String name;

    @NotBlank(message = "Product description is required")
    @Size(max = 100, message = "Product description cannot exceed 100 characters")
    private String description;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.01", message = "Product price must be greater than zero")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @NotNull(message = "Product stock is required")
    @PositiveOrZero(message = "Product stock cannot be negative")
    private Integer stock;

    @NotNull(message = "Product categoryId is required")
    private Long categoryId;
}
