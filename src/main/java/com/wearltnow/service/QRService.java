package com.wearltnow.service;

import com.wearltnow.dto.request.QRRequest;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.cloudinary.json.JSONObject;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.text.DecimalFormat;


@Service
@RequiredArgsConstructor
public class QRService {

        private final RestTemplate restTemplate;

    public String createQrCode(QRRequest qrRequest) {
        // Gán giá trị cho addInfo từ orderId
        qrRequest.setAddInfo("" + qrRequest.getPaymentId());
        // Gán giá trị cho amount từ totalAmount và định dạng lại cho đúng
        DecimalFormat df = new DecimalFormat("#.##");
        qrRequest.setAmount(df.format(qrRequest.getTotalAmount())); // Định dạng số thập phân thành chuỗi

       // System.out.println("Request to VietQR: " + qrRequest);

        // Gửi yêu cầu đến API VietQR và nhận phản hồi
        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://api.vietqr.io/v2/generate", qrRequest, String.class
        );

        // Kiểm tra nếu phản hồi thành công
        String desc = null;
        if (response.getStatusCode().is2xxSuccessful()) {
            String jsonResponse = response.getBody();
            // Phân tích phản hồi JSON
            JSONObject jsonObject = new JSONObject(jsonResponse);
            String code = jsonObject.getString("code");
            desc = jsonObject.getString("desc");

            if ("00".equals(code)) {
                // Lấy thông tin mã QR từ phản hồi
                String qrCodeDataUrl = jsonObject.getJSONObject("data").getString("qrDataURL");
                return qrCodeDataUrl;
            } else {
                throw new AppException(ErrorCode.QR_CODE_GENERATION_FAILED);
            }
        }
        throw new AppException(ErrorCode.QR_CODE_GENERATION_FAILED);
    }


}
