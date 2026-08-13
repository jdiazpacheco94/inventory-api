package com.jadp1994.inventoryapi.service.category;

import com.jadp1994.inventoryapi.dto.category.CategoryRequest;
import com.jadp1994.inventoryapi.dto.category.CategoryResponse;
import com.jadp1994.inventoryapi.model.Category;

import java.util.List;

public interface CategoryService {

    CategoryResponse findById(Long id);

    List<CategoryResponse> findAll();

    CategoryResponse create(CategoryRequest request);

    CategoryResponse update(Long id, CategoryRequest request);

    void delete(Long id);

    Category getEntityById(Long id);
}
