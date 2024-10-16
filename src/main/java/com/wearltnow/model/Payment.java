package com.wearltnow.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "payments")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment extends AbstractModel{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private BigDecimal amount;
    private String paymentStatus;

    @OneToOne(mappedBy = "payment")
    private Order order;
    @OneToOne
    @JoinColumn(name = "payment_type_id", referencedColumnName = "paymentTypeId")
    private PaymentTypes paymentType;

    // Getters and Setters
}

