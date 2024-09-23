package com.wearltnow.service;

import com.wearltnow.dto.request.PermissionRequest;
import com.wearltnow.dto.request.RoleRequest;
import com.wearltnow.dto.response.PermissionResponse;
import com.wearltnow.dto.response.RoleResponse;
import com.wearltnow.mapper.PermissionMapper;
import com.wearltnow.mapper.RoleMapper;
import com.wearltnow.model.Permission;
import com.wearltnow.model.Role;
import com.wearltnow.repository.PermissionRepository;
import com.wearltnow.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleService {
   RoleRepository roleRepository;
   RoleMapper roleMapper;
   PermissionRepository permissionRepository;

    public RoleResponse create(RoleRequest request) {
        var role = roleMapper.toRole(request);

        var permissions = permissionRepository.findAllById(request.getPermissions());
        role.setPermissions(new HashSet<>(permissions));

        roleRepository.save(role);
        return roleMapper.toRoleResponse(role);
    }
    public List<RoleResponse> getAll() {
        return roleRepository.findAll().stream().map(roleMapper::toRoleResponse).toList();
    }
    public void delete(String id) {
        roleRepository.deleteById(id);
    }
    }
