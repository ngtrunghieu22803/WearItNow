package com.wearltnow.model;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "suppliers")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Supplier extends AbstractModel{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long supplierId;

    String description;
    String email;
    String contactPerson;
    String name;
    String website;
    String phone;
    String taxCode;

    @OneToMany(mappedBy = "supplier")
    List<Category> categories;
}

