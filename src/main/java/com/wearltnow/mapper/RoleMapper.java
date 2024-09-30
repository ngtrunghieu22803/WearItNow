package com.wearltnow.mapper;

import com.wearltnow.dto.request.PermissionRequest;
import com.wearltnow.dto.request.RoleRequest;
import com.wearltnow.dto.response.PermissionResponse;
import com.wearltnow.dto.response.RoleResponse;
import com.wearltnow.model.Permission;
import com.wearltnow.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
