package com.wearltnow.model;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private String name;
    private LocalDateTime createdAt;
    private BigDecimal amount;
    private String paymentStatus;

    @OneToMany(mappedBy = "payment")
    private List<Order> orders;
    @OneToOne
    @JoinColumn(name = "payment_type_id", referencedColumnName = "paymentTypeId")
    private PaymentTypes paymentType;

    // Getters and Setters
}

