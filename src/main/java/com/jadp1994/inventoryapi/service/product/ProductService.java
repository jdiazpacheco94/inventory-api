package com.jadp1994.inventoryapi.service.product;

import com.jadp1994.inventoryapi.dto.product.ProductPatchRequest;
import com.jadp1994.inventoryapi.dto.product.ProductRequest;
import com.jadp1994.inventoryapi.dto.product.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponse findById(Long id);

    List<ProductResponse> findAll();

    Page<ProductResponse> findAll(Pageable pageable);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);

    ProductResponse patch(Long id, ProductPatchRequest request);
}
