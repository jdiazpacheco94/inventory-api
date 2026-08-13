package com.jadp1994.inventoryapi.exception.exceptions.category;

public class CategoryNotFoundException extends RuntimeException {

    public CategoryNotFoundException(Long id) {
        super(String.format("Category with id: '%d' wasn't found", id));
    }
}
