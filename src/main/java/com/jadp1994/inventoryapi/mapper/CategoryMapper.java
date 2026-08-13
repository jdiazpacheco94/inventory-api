package com.jadp1994.inventoryapi.mapper;

import com.jadp1994.inventoryapi.dto.category.CategoryRequest;
import com.jadp1994.inventoryapi.dto.category.CategoryResponse;
import com.jadp1994.inventoryapi.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {
        return new Category(
                null,
                request.getName()
        );
    }

    public CategoryResponse toResponse(Category response) {
        return new CategoryResponse(
                response.getId(),
                response.getName()
        );
    }
}
