package com.wearltnow.model;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "shippings")
public class Shipping extends AbstractModel{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shippingId;

    private String shippingStatus;
    private String trackingNumber;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    // Getters and Setters
}

