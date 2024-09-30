package com.wearltnow.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long userId;

    String username;
    String password;
    String lastname;
    String firstname;
    String phone;
    String email;
    Boolean gender;
    String address;
    LocalDate dob;
    LocalDateTime createdAt;

    @OneToMany(mappedBy = "user")
    List<Order> orders;

    @ManyToMany
    Set<Role> roles;
}

