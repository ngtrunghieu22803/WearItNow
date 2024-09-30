package com.wearltnow.mapper;

import com.wearltnow.dto.request.PermissionRequest;
import com.wearltnow.dto.request.UserCreationRequest;
import com.wearltnow.dto.request.UserUpdateRequest;
import com.wearltnow.dto.response.PermissionResponse;
import com.wearltnow.dto.response.UserResponse;
import com.wearltnow.model.Permission;
import com.wearltnow.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);
    PermissionResponse toPermissionResponse(Permission permission);
}
