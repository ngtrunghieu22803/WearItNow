package com.wearltnow.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SupplierUpdateRequest {
    String description;
    String contactPerson;
    String name;
    String website;
    String phone;
    String taxCode;
}
