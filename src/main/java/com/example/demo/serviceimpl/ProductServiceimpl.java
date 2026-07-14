package com.example.demo.serviceimpl;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductServiceimpl implements ProductService {
    private final ProductRepository repo;
    public ProductServiceimpl(ProductRepository repo){this.repo=repo;}
    public Product addProduct(Product product){return repo.save(product);}
    public List<Product> getAllProducts(){return repo.findAll();}
    public List<Product> searchProducts(String keyword){return keyword==null||keyword.isBlank()?repo.findAll():repo.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword,keyword);}
    public Product getProductById(Integer id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Product not found: "+id));}
    public Product updateProduct(Integer id,Product product){Product existing=getProductById(id);existing.setName(product.getName());existing.setDescription(product.getDescription());existing.setPrice(product.getPrice());existing.setCategory(product.getCategory());existing.setImage(product.getImage());return repo.save(existing);}
    public void deleteProduct(Integer id){if(!repo.existsById(id))throw new IllegalArgumentException("Product not found: "+id);repo.deleteById(id);}
}
