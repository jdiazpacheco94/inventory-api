package com.jadp1994.inventoryapi.exception.exceptions.product;

public class ProductAlreadyExistsException extends RuntimeException {
    public ProductAlreadyExistsException(String name, String categoryName) {
        super(String.format("The product '%s' already exists in the category '%s'",
                name, categoryName));
    }
}
