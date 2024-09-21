package com.wearltnow.model;
import jakarta.persistence.*;
@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long invoiceId;

    private Double totalAmount;
    private String createdAt;
    private String invoiceNumber;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // Getters and setters
}
