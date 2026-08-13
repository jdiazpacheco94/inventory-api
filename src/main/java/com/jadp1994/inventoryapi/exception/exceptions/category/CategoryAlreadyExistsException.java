package com.jadp1994.inventoryapi.exception.exceptions.category;

public class CategoryAlreadyExistsException extends RuntimeException {

    public CategoryAlreadyExistsException(String name) {
        super(String.format("The category '%s' already exists", name));
    }
}
