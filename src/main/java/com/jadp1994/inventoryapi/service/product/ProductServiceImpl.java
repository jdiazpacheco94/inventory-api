package com.jadp1994.inventoryapi.service.product;

import com.jadp1994.inventoryapi.dto.product.ProductPatchRequest;
import com.jadp1994.inventoryapi.dto.product.ProductRequest;
import com.jadp1994.inventoryapi.dto.product.ProductResponse;
import com.jadp1994.inventoryapi.exception.exceptions.product.ProductAlreadyExistsException;
import com.jadp1994.inventoryapi.exception.exceptions.product.ProductNotFoundException;
import com.jadp1994.inventoryapi.mapper.ProductMapper;
import com.jadp1994.inventoryapi.model.Category;
import com.jadp1994.inventoryapi.model.Product;
import com.jadp1994.inventoryapi.repository.ProductRepository;
import com.jadp1994.inventoryapi.service.category.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;
    private final CategoryService categoryService;

    @Override
    public ProductResponse findById(Long id) {
        return mapper.toResponse(getEntityById(id));
    }

    @Override
    public List<ProductResponse> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public Page<ProductResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    @Transactional
    public ProductResponse create(ProductRequest request) {
        Category category = categoryService.getEntityById(request.getCategoryId());
        validateUniqueProduct(request.getName(), category);

        Product saved = repository.save(mapper.toEntity(request, category));
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = getEntityById(id);
        Category category = categoryService.getEntityById(request.getCategoryId());

        boolean nameChanged = !product.getName().equals(request.getName());
        boolean categoryChanged = !product.getCategory().getId().equals(category.getId());

        if (nameChanged || categoryChanged) {
            validateUniqueProduct(request.getName(), category);
        }

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setCategory(category);

        Product updated = repository.save(product);

        return mapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Product product = getEntityById(id);
        repository.delete(product);
    }

    @Transactional
    @Override
    public ProductResponse patch(Long id, ProductPatchRequest request) {

        Product product = getEntityById(id);
        Category category = product.getCategory();

        if (request.getCategoryId() != null) {
            category = categoryService.getEntityById(request.getCategoryId());
        }

        String name = request.getName() != null ? request.getName() : product.getName();

        boolean nameChanged = !product.getName().equals(name);
        boolean categoryChanged = !product.getCategory().getId().equals(category.getId());

        if (nameChanged || categoryChanged) {
            validateUniqueProduct(name, category);
        }

        if (request.getName() != null) {
            product.setName(request.getName());
        }

        if (request.getDescription() != null) {
            product.setDescription(request.getDescription());
        }

        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }

        if (request.getStock() != null) {
            product.setStock(request.getStock());
        }

        if (request.getCategoryId() != null) {
            product.setCategory(category);
        }

        Product updated = repository.save(product);

        return mapper.toResponse(updated);
    }

    private Product getEntityById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ProductNotFoundException(id));
    }

    private void validateUniqueProduct(String productName, Category category) {
        if (repository.existsByNameAndCategoryId(productName, category.getId())) {
            throw new ProductAlreadyExistsException(productName, category.getName());
        }
    }

}
