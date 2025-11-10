package com.stockflow.service;

import com.stockflow.entity.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    Product getProductBySku(String sku);
}
