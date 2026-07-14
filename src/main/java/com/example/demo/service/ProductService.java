package com.example.demo.service;
import com.example.demo.entity.Product;
import java.util.List;
public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    List<Product> searchProducts(String keyword);
    Product getProductById(Integer id);
    Product updateProduct(Integer id, Product product);
    void deleteProduct(Integer id);
}
