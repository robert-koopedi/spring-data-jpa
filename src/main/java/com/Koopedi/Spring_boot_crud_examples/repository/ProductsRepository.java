package com.Koopedi.Spring_boot_crud_examples.repository;

import com.Koopedi.Spring_boot_crud_examples.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductsRepository extends JpaRepository<Product, Integer> {
    List<Product> findAllByName(String name);
}

