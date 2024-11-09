package com.wearltnow.dto.response;

import com.wearltnow.model.Category;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SupplierResponse {
    Long supplierId;
    String description;
    String email;
    String contactPerson;
    String name;
    String website;
    String phone;
    String taxCode;
}
