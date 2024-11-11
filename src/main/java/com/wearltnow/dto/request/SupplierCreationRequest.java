package com.wearltnow.dto.request;

import com.wearltnow.model.Category;
import jakarta.persistence.OneToMany;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SupplierCreationRequest {
    String description;
    String email;
    String contactPerson;
    String name;
    String website;
    String phone;
    String taxCode;
}
