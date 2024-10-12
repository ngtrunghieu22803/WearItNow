package com.wearltnow.model;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "suppliers")
public class Supplier extends AbstractModel{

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

    @OneToMany(mappedBy = "supplier")
    private List<Category> categories;
}

