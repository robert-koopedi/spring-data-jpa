package com.Koopedi.Spring_boot_crud_examples.service;

import com.Koopedi.Spring_boot_crud_examples.entity.Product;
import com.Koopedi.Spring_boot_crud_examples.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductsRepository repository;

    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> saveProducts(List<Product> products) {
        return repository.saveAll(products);
    }

    public List<Product> getProducts() {
        return repository.findAll();
    }

    public Optional<Product> getProductById(int id) {
        return repository.findById(id);
    }

    public List<Product> getProductByName(String name) {
        return repository.findAllByName(name);
    }

    public String deleteProduct(int id) {
        repository.deleteById(id);
        return "Product removed !! ID: " + id;
    }



//    public Product updateProduct(Product product) {
//
//        Product existingProduct = repository.findById(product.getid()).orElse(null);
//      if (existingProduct != null) {
//            existingProduct.setName(product.getName());
//            existingProduct.setQuantity(product.getQuantity());
//            existingProduct.setPrice(product.getPrice());
//            return repository.save(existingProduct);
//        }
//    }
}
