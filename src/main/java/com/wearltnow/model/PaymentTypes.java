package com.wearltnow.model;
import jakarta.persistence.*;
@Entity
@Table(name = "payment_types")
public class PaymentTypes extends AbstractModel{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentTypeId;

    private String name;

    @OneToOne
    @JoinColumn(name = "payment_id", referencedColumnName = "paymentId")
    private Payment payment;

    // Getters and setters
}
