package com.wearltnow.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserAddressGroupCreationRequest {
    Long userId;
    String toName;
    String toPhone;
    String toWardCode;
    String toAddress;
    Integer toDistrictId;
    String toWardName;
    String toDistrictName;
    Integer toProvinceId;
    String toProvinceName;
}
