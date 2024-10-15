package com.wearltnow.repository;

import com.wearltnow.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p JOIN p.category c LEFT JOIN c.parentCategory parent "
            + "WHERE c.slug LIKE %:slug% OR parent.slug LIKE %:slug%")
    List<Product> findByCategorySlug(@Param("slug") String slug);
}
