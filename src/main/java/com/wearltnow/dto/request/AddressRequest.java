package com.wearltnow.dto.request;

import lombok.Data;

@Data
public class AddressRequest {
    private String toName;          // Tên người nhận
    private String toPhone;         // Số điện thoại người nhận
    private String toWardCode;      // Mã phường/xã
    private String toAddress;       // Địa chỉ chi tiết
    private int toDistrictId;      // ID quận/huyện
}
