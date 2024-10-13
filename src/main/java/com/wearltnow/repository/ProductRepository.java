package com.wearltnow.repository;

import com.wearltnow.model.Product;
import org.hibernate.annotations.SQLDelete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByDeletedFalse();
    Optional<Product> findByProductIdAndDeletedFalse(Long productId);
    List<Product> findByCategorySlug(String slug);
}
