package com.wearltnow.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    @Size(min = 3, message = "USERNAME_INVALID")
    @NotBlank
    String username;

    @Size(min = 8, message = "PASSWORD_INVALID")
    String password;

    String lastname;
    String firstname;
    String phone;

    @Email
    String email;

    Boolean gender;
}
