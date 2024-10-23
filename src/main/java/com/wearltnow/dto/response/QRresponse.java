package com.wearltnow.dto.response;

import lombok.Data;

@Data
public class QRresponse {
    private String qrCodeUrl;
    private String amount;
    private String addInfo;

}
