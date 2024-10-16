package com.wearltnow.repository;

import com.wearltnow.model.Product;
import com.wearltnow.model.ProductInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductInventoryRepository  extends JpaRepository<ProductInventory, Long> {

    List<ProductInventory> findAllByProduct(Product product);
}
