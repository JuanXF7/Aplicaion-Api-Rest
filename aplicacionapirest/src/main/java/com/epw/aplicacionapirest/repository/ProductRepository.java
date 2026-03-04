package com.epw.aplicacionapirest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.epw.aplicacionapirest.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
