package com.wearltnow.model;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


    @Entity
    @Table(name = "order_details")
    public class OrderDetail {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long orderDetailId;

        private BigDecimal price;
        private Integer quantity;
        private LocalDateTime createdAt;

        @ManyToOne
        @JoinColumn(name = "order_id")
        private Order order;

        @ManyToOne
        @JoinColumn(name = "product_id")
        private Product product;

        // Getters and setters
    }


