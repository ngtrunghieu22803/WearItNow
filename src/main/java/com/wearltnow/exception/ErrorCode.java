package com.wearltnow.exception;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;


import java.util.Locale;

@AllArgsConstructor
@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(999, "Uncategorized Error", HttpStatus.INTERNAL_SERVER_ERROR),
    KEY_INVALID(1001, "Uncategorized Error", HttpStatus.BAD_REQUEST),
    USER_EXISTED(1002, "User already existed", HttpStatus.NOT_FOUND),
    USER_NOTFOUND(1003, "User Not Found", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(1004, "User Not Existed", HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(1005, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1006, "You do not have permission", HttpStatus.FORBIDDEN),
    ROLE_NOT_FOUND(1006, "Role Not Found", HttpStatus.BAD_REQUEST),
    INVALID_TOKEN(1007, "Invalid Token", HttpStatus.UNAUTHORIZED),
    USERNAME_PASSWORD_INCORRECT(1008, "Username or Password Incorrect", HttpStatus.BAD_REQUEST),
    EMAIL_EXISTED(1009, "Email already existed", HttpStatus.CONFLICT),

    VALIDATION_ERROR(422, "validation.error", HttpStatus.BAD_REQUEST), // Mã lỗi chung cho validation
    ;
    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;
    public String getMessage(MessageSource messageSource, Locale locale) {
        return messageSource.getMessage(message, null, locale);
    }
}
