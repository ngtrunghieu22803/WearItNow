package com.wearltnow.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    Long userId;
    String username;
    String password;
    String lastname;
    String firstname;
    String phone;
    String email;
    Boolean gender;
    String address;
    LocalDate birthday;
}
