package com.jadp1994.inventoryapi.repository;

import com.jadp1994.inventoryapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByName(String name);
}
