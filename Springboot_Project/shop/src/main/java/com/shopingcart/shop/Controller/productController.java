package com.shopingcart.shop.controller;

import com.shopingcart.shop.model.Product;
import com.shopingcart.shop.services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products") // base URL for all product operations
public class productController {

    @Autowired
    private ProductServices service;

    // 🟢 Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getProductList();
    }

    // 🟢 Get product by ID
    @GetMapping("/{prodID}")
    public Product getProductByID(@PathVariable int prodID) {
        return service.getProductbyID(prodID);
    }

    // 🟢 Add a new product
    @PostMapping
    public String addProduct(@RequestBody Product product) {
        service.addproduct(product);
        return "✅ Product added successfully!";
    }

    // 🔴 Delete product by ID
    @DeleteMapping("/{prodID}")
    public String deleteProductByID(@PathVariable int prodID) {
        return service.deleteprodbyID(prodID);
    }

    // 🟡 Update product by ID
    @PutMapping("/{prodID}")
    public String updateProductByID(@PathVariable int prodID, @RequestBody Product updatedProduct) {
        return service.updateprodbyID(prodID, updatedProduct);
    }
}
