package com.wearltnow.model;
import jakarta.persistence.*;

@Entity
@Table(name = "suppliers")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long supplierId;

    private String description;
    private String email;
    private String contactPerson;
    private String name;
    private String website;
    private String phone;
    private String taxCode;
    private String createdAt;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}

