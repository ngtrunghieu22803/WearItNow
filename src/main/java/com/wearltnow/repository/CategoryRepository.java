package com.wearltnow.repository;

import com.wearltnow.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface CategoryRepository extends JpaRepository<Category, Long> {
    Page<Category> findAllByDeletedFalse(Pageable pageable);

    @Query("SELECT c FROM Category c WHERE c.slug LIKE %:slug%")
    Page<Category> findSlug(@Param("slug") String slug, Pageable pageable);
}
