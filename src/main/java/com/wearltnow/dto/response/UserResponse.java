package com.wearltnow.dto.response;

import com.wearltnow.model.Role;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    Long userId;
    String username;
    String lastname;
    String firstname;
    String phone;
    String email;
    Boolean gender;
    String address;
    LocalDate dob;

    Set<RoleResponse> roles;
}
