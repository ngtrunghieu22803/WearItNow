package com.wearltnow.exception;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ErrorCode {
    UNCATEGORIED_EXCEPTION(999, "Uncategorized Error"),
    KEY_INVALID(1001, "Uncategorized Error"),
    USER_EXISTED(1002, "User already existed"),
    USER_NOTFOUND(1003, "User Not Found"),

    USERNAME_INVALID(1003, "Username must be at least 3 characters"),
    PASSWORD_INVALID(1004, "Password must be at least 8 characters"),
;
    private int code;
    private String message;

    public void setCode(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
