package com.jadp1994.inventoryapi.exception.exceptions.category;

public class CategoryHasProductsException extends RuntimeException {
    public CategoryHasProductsException(String categoryName) {
        super(String.format(
                "Cannot delete category '%s' because it has associated products.",
                categoryName
        ));
    }
}
