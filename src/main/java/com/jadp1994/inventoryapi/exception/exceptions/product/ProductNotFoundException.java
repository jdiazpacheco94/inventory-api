package com.jadp1994.inventoryapi.exception.exceptions.product;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super(String.format("Product with id: '%d' wasn't found", id));
    }
}
