package com.wearltnow.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "users_roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    @ManyToOne
    @MapsId("userUserId")
    @JoinColumn(name = "user_user_id")
    private User user;

    @ManyToOne
    @MapsId("rolesName")
    @JoinColumn(name = "roles_name")
    private Role role;
}