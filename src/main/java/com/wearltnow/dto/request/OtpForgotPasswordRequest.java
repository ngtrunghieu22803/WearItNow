package com.wearltnow.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OtpForgotPasswordRequest {
    String email;
    String otp;
    String newPassword;
}
