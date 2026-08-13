package com.jadp1994.inventoryapi.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class CategoryRequest {

    @NotBlank(message = "Category name is required")
    @Size(max = 30, message = "Category name cannot exceed 30 characters")
    private String name;
}
