package com.semicore.jparel.services;

import com.semicore.jparel.entities.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product addProduct(Product product);
}
