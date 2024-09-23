package com.wearltnow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String username;
    private String password;
    private String lastname;
    private String firstname;
    private String phone;
    private String email;
    private Boolean gender;
    private String address;
    private LocalDate birthday;
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "user")
    private List<Order> orders;

    @ManyToMany
    @JoinTable(
            name = "user_roles",  // Tên bảng pivot
            joinColumns = @JoinColumn(name = "user_id"),  // Cột user_id trong bảng pivot
            inverseJoinColumns = @JoinColumn(name = "role_id")  // Cột role_id trong bảng pivot
    )
    private List<Role> roles;
    // Getters and setters
}

