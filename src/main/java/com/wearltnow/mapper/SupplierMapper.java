package com.wearltnow.mapper;

import com.wearltnow.dto.request.SupplierCreationRequest;
import com.wearltnow.dto.request.SupplierUpdateRequest;
import com.wearltnow.dto.request.UserUpdateRequest;
import com.wearltnow.dto.response.SupplierResponse;
import com.wearltnow.model.Supplier;
import com.wearltnow.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SupplierMapper {
    Supplier toSupplier(SupplierCreationRequest supplier);

    SupplierResponse toSupplierResponse(Supplier supplier);

    void updateSupplier(@MappingTarget Supplier supplier, SupplierUpdateRequest request);
}
