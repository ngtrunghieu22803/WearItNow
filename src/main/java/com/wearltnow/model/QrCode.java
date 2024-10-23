package com.wearltnow.model;

import jakarta.persistence.*;

@Entity

public class QrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNo;
    private String accountName;
    private String acqId;
    private String addInfo;
    private String amount;
    private String template;
    private String qrCodeUrl; // URL của mã QR sau khi tạo

    public String getQrCodeUrl() {
        return qrCodeUrl;
    }

    public void setQrCodeUrl(String qrCodeUrl) {
        this.qrCodeUrl = qrCodeUrl;
    }
}
