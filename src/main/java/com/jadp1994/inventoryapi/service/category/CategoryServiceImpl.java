package com.jadp1994.inventoryapi.service.category;

import com.jadp1994.inventoryapi.dto.category.CategoryRequest;
import com.jadp1994.inventoryapi.dto.category.CategoryResponse;
import com.jadp1994.inventoryapi.exception.exceptions.category.CategoryAlreadyExistsException;
import com.jadp1994.inventoryapi.exception.exceptions.category.CategoryHasProductsException;
import com.jadp1994.inventoryapi.exception.exceptions.category.CategoryNotFoundException;
import com.jadp1994.inventoryapi.mapper.CategoryMapper;
import com.jadp1994.inventoryapi.model.Category;
import com.jadp1994.inventoryapi.repository.CategoryRepository;
import com.jadp1994.inventoryapi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final ProductRepository productRepository;
    private final CategoryMapper mapper;

    @Override
    public CategoryResponse findById(Long id) {
        return mapper.toResponse(getEntityById(id));
    }

    @Override
    public List<CategoryResponse> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        validateUniqueName(request.getName());

        Category saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = getEntityById(id);

        if (!category.getName().equals(request.getName())) {
            validateUniqueName(request.getName());
        }

        category.setName(request.getName());
        Category updated = repository.save(category);
        return mapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Category category = getEntityById(id);
        if (productRepository.existsByCategoryId(id)) {
            throw new CategoryHasProductsException(category.getName());
        }
        repository.delete(category);
    }

    @Override
    public Category getEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    private void validateUniqueName(String name) {
        if (repository.existsByName(name)) {
            throw new CategoryAlreadyExistsException(name);
        }
    }
}
