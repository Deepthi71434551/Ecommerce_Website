package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Product name is required")
    private String name;
    @Column(length = 1000)
    @NotBlank(message = "Description is required")
    private String description;
    @NotNull(message = "Price is required") @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;
    @NotBlank(message = "Category is required")
    private String category;
    private String image;
    public Product() {}
    public Product(Integer id,String name,String description,BigDecimal price,String category,String image){this.id=id;this.name=name;this.description=description;this.price=price;this.category=category;this.image=image;}
    public Integer getId(){return id;} public void setId(Integer id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal price){this.price=price;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getImage(){return image;} public void setImage(String image){this.image=image;}
}
