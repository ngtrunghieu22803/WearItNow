package com.wearltnow.controller;

import com.wearltnow.dto.request.QRRequest;
import com.wearltnow.dto.response.QRresponse;
import com.wearltnow.service.QRService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/qr-codes")
@RequiredArgsConstructor
public class QRcodeController {
    private final QRService qrService;

    @PostMapping("/create-qr-code")
    public ResponseEntity<String> createQRcode(@RequestBody @Valid QRRequest qrRequest) {
        String qrCodeUrl = qrService.createQrCode(qrRequest);
        return ResponseEntity.ok(qrCodeUrl);
    }


}
