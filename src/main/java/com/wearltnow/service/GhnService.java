package com.wearltnow.service;

import com.wearltnow.dto.request.GhnOrderRequest;
import com.wearltnow.dto.response.GhnOrderResponse; // Assume you have a response DTO
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Service
public class GhnService {
    @Value("${ghn.api.url}") // Store in application.properties
    private String apiUrl;

    @Value("${ghn.access.token}") // Store in application.properties
    private String accessToken;

    private final RestTemplate restTemplate;

    @Autowired
    public GhnService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GhnOrderResponse createOrder(GhnOrderRequest orderRequest) {
        setDefaultValues(orderRequest);// Mặc định kiểu thanh toán
        // Các thiết lập khác cho orderRequest ...

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Token", accessToken);
        String SHOP_ID = "194821";
        headers.set("ShopId", SHOP_ID);

        HttpEntity<GhnOrderRequest> requestEntity = new HttpEntity<>(orderRequest, headers);

        // Thực hiện yêu cầu và nhận phản hồi
        ResponseEntity<GhnOrderResponse> responseEntity = restTemplate.postForEntity(apiUrl, requestEntity, GhnOrderResponse.class);

        // Trả về nội dung GhnOrderResponse từ ResponseEntity
        return responseEntity.getBody();
    }


    private void setDefaultValues(GhnOrderRequest orderRequest) {
        orderRequest.setPayment_type_id(2);
        orderRequest.setNote("Gửi hàng quần áo");
        orderRequest.setRequired_note("KHONGCHOXEMHANG");
        orderRequest.setFrom_name("WearLTNow");
        orderRequest.setFrom_phone("0921964792");
        orderRequest.setFrom_address("102 Lê Văn Thọ, Phường 11, Gò Vấp, HCM");
        orderRequest.setFrom_ward_name("Phường 11");
        orderRequest.setFrom_district_name("Gò Vấp");
        orderRequest.setFrom_province_name("HCM");
        orderRequest.setReturn_phone("0921964792");
        orderRequest.setReturn_address("102 Lê Văn Thọ, Phường 11, Gò Vấp, HCM");
        orderRequest.setReturn_ward_code("");
        orderRequest.setReturn_district_id(null);
        orderRequest.setWeight(500);
        orderRequest.setLength(30);
        orderRequest.setWidth(20);
        orderRequest.setHeight(5);
        orderRequest.setInsurance_value(10000);
        orderRequest.setService_id(0);
        orderRequest.setService_type_id(2);
        orderRequest.setPick_station_id(1444);
        orderRequest.setDeliver_station_id(null);
        orderRequest.setPick_shift(List.of(2));

        // Fixed recipient details
//        orderRequest.setTo_name("Nguyễn Văn A");
//        orderRequest.setTo_phone("0979337724");
//        orderRequest.setTo_ward_code("20308");
//        orderRequest.setTo_address("123 Đường ABC, Phường XYZ, Quận 1, TP.HCM");
//        orderRequest.setContent("acb");
//        orderRequest.setTo_district_id(1444);
    }
}
