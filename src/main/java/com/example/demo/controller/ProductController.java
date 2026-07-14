package com.example.demo.controller;
import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
@Controller
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service){this.service=service;}
    private boolean loggedIn(HttpSession session){return session.getAttribute("user")!=null;}
    @GetMapping("/products") public String products(@RequestParam(required=false) String keyword,Model model,HttpSession session){if(!loggedIn(session))return "redirect:/login";model.addAttribute("products",service.searchProducts(keyword));model.addAttribute("keyword",keyword==null?"":keyword);return "products";}
    @GetMapping("/add-product") public String addPage(Model model,HttpSession session){if(!loggedIn(session))return "redirect:/login";model.addAttribute("product",new Product());model.addAttribute("pageTitle","Add Product");return "AddProduct";}
    @PostMapping("/add-product") public String addProduct(@Valid @ModelAttribute Product product,BindingResult result,Model model,HttpSession session){if(!loggedIn(session))return "redirect:/login";if(result.hasErrors()){model.addAttribute("pageTitle","Add Product");return "AddProduct";}service.addProduct(product);return "redirect:/products?success=added";}
    @GetMapping("/edit-product/{id}") public String editPage(@PathVariable Integer id,Model model,HttpSession session){if(!loggedIn(session))return "redirect:/login";model.addAttribute("product",service.getProductById(id));model.addAttribute("pageTitle","Edit Product");return "AddProduct";}
    @PostMapping("/edit-product/{id}") public String editProduct(@PathVariable Integer id,@Valid @ModelAttribute Product product,BindingResult result,Model model,HttpSession session){if(!loggedIn(session))return "redirect:/login";if(result.hasErrors()){model.addAttribute("pageTitle","Edit Product");return "AddProduct";}service.updateProduct(id,product);return "redirect:/products?success=updated";}
    @PostMapping("/delete-product/{id}") public String deleteProduct(@PathVariable Integer id,HttpSession session){if(!loggedIn(session))return "redirect:/login";service.deleteProduct(id);return "redirect:/products?success=deleted";}
}
