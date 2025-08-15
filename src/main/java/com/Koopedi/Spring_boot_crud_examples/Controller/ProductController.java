package com.Koopedi.Spring_boot_crud_examples.Controller;

import com.Koopedi.Spring_boot_crud_examples.entity.Product;
import com.Koopedi.Spring_boot_crud_examples.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/addProduct")
    public Product addProduct(@RequestBody Product product) {
        return service.saveProduct(product);
    }

    @PostMapping("/addProducts")
    public List<Product> addProduct(@RequestBody List<Product> products) {
        return service.saveProducts(products);
    }

    @GetMapping("/products")
    public List<Product> findAllProducts() {
        return service.getProducts();
    }

    @GetMapping("/product/{id}")
    public Optional<Product> findProductById(@PathVariable("id") int id) {
        return service.getProductById(id);
    }

    @GetMapping("/product/{name}")
    public List<Product> findProductByName(@PathVariable String name) {
        return service.getProductByName(name);
    }

//    @PutMapping("/update")
//    public Product updateProducts(@PathVariable int id) {
//        Product product = findProductById(int id);
//        return service.updateProduct(product);
//    }

    @DeleteMapping("/delete-product/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }
}
