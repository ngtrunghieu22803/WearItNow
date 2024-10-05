package com.wearltnow.controller;

import com.nimbusds.jose.JOSEException;
import com.wearltnow.dto.request.*;
import com.wearltnow.dto.response.ApiResponse;
import com.wearltnow.dto.response.AuthenticationResponse;
import com.wearltnow.dto.response.IntrospectResponse;
import com.wearltnow.service.AuthenticationService;
import com.wearltnow.utils.MessageUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;
    MessageUtils messageUtils;


    @PostMapping("/log-in")
    ApiResponse<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        var result = authenticationService.authenticated(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .message(messageUtils.getAttributeMessage("login.success"))
                .result(result)
                .build();
    }

    @PostMapping("/register")
    ApiResponse<Void> register(@RequestBody RegisterRequest request){
        authenticationService.register(request);
        return ApiResponse.<Void>builder()
                .message(messageUtils.getAttributeMessage("register.success"))
                .build();
    }

    @PostMapping("/introspect")
    ApiResponse<IntrospectResponse> introspect(@RequestBody IntrospectRequest request) throws ParseException, JOSEException {
        var result = authenticationService.introspect(request);
        return ApiResponse.<IntrospectResponse>builder()
                .result(result)
                .build();
    }

    @PostMapping("/refresh")
    ApiResponse<AuthenticationResponse> login(@RequestBody RefreshRequest request) throws ParseException, JOSEException {
        var result = authenticationService.refreshToken(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .result(result)
                .build();
    }


    @PostMapping("/logout")
    ApiResponse<Void> logout(@RequestBody LogoutRequest request) throws ParseException, JOSEException {
        authenticationService.logout(request);
        return ApiResponse.<Void>builder()
                .message(messageUtils.getAttributeMessage("logout.success"))
                .build();
    }
}
