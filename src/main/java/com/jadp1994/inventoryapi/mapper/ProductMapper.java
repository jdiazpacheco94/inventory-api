package com.jadp1994.inventoryapi.mapper;

import com.jadp1994.inventoryapi.dto.product.ProductRequest;
import com.jadp1994.inventoryapi.dto.product.ProductResponse;
import com.jadp1994.inventoryapi.model.Category;
import com.jadp1994.inventoryapi.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final CategoryMapper categoryMapper;

    public Product toEntity(ProductRequest request, Category category) {

        return new Product(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock(),
                category
        );
    }

    public ProductResponse toResponse(Product response) {
        return new ProductResponse(
                response.getId(),
                response.getName(),
                response.getDescription(),
                response.getPrice(),
                response.getStock(),
                categoryMapper.toResponse(response.getCategory()),
                response.getCreationDate()
        );
    }
}
