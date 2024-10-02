package com.wearltnow.mapper;

import com.wearltnow.dto.request.PermissionRequest;
import com.wearltnow.dto.response.PermissionResponse;
import com.wearltnow.model.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);
    PermissionResponse toPermissionResponse(Permission permission);
}
