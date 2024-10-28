package com.wearltnow.specification;

import com.wearltnow.model.Product;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class ProductSpecification {

    public static Specification<Product> isNotDeleted() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.isFalse(root.get("deleted"));
    }

    public static Specification<Product> hasName(String productName) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + productName.toLowerCase() + "%");
    }

    public static Specification<Product> inCategory(Long categoryId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("category").get("categoryId"), categoryId);
    }

    public static Specification<Product> priceGreaterThanOrEqualTo(Double minPrice) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    public static Specification<Product> priceLessThanOrEqualTo(Double maxPrice) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice);
    }

    public static Specification<Product> hasColor(String color) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("productInventories").get("color"), color);
    }

    public static Specification<Product> hasSize(String productSize) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("productInventories").get("size"), productSize);
    }

    public static Specification<Product> createdDateBetween(LocalDate from, LocalDate to) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.between(root.get("created_at"), from, to);
    }
}
