package com.wearltnow.repository;

import com.wearltnow.model.CartItem;
import com.wearltnow.model.Product;
import com.wearltnow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByUserAndProduct(User user, Product productId);
    List<CartItem> findByUser(User user);
    List<CartItem> findByUserId(Long userId);
    // Có thể thêm các phương thức tùy chỉnh khác nếu cần
}
