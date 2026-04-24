package com.example.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*") // ✅ allows frontend to call backend
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // ================= GET ALL =================
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // ================= GET BY ID =================
    // ⭐ VERY IMPORTANT for Edit button
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    // ================= CREATE =================
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repository.save(product);
    }

    // ================= UPDATE =================
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product newProduct) {

        return repository.findById(id).map(product -> {

            // ✅ update ALL fields
            product.setName(newProduct.getName());
            product.setPrice(newProduct.getPrice());
            product.setQuantity(newProduct.getQuantity());
            product.setBarcode(newProduct.getBarcode());
            product.setExpiryTime(newProduct.getExpiryTime());

            return repository.save(product);

        }).orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
    }
}