package com.wearltnow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cart_items")
public class CartItem{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Khóa chính

    @Column(name = "product_id", nullable = false)
    private Long productId; // ID sản phẩm

    @Column(name = "user_id", nullable = false)
    private Long userId; // ID sản phẩm

    @Column(nullable = false)
    private Integer quantity; // Số lượng sản phẩm f

     @ManyToOne
     @JoinColumn(name = "product_id", insertable = false, updatable = false)
     private Product product;

     @ManyToOne
     @JoinColumn(name = "user_id", insertable = false, updatable = false)
     private User user;
}
