package com.jadp1994.inventoryapi.repository;

import com.jadp1994.inventoryapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByNameAndCategoryId(String name, Long categoryId);

    boolean existsByCategoryId(Long categoryId);
}
