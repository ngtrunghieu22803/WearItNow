package com.wearltnow.repository;

import com.wearltnow.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    void deleteByProductId(Long productId);
}
