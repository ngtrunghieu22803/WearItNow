package com.wearltnow.service;

import com.wearltnow.dto.request.RoleRequest;
import com.wearltnow.dto.request.UserRoleRequest;
import com.wearltnow.dto.response.RoleResponse;
import com.wearltnow.dto.response.UserRoleResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.RoleMapper;
import com.wearltnow.repository.PermissionRepository;
import com.wearltnow.repository.RoleRepository;
import com.wearltnow.repository.UserRepository;
import com.wearltnow.repository.UserRoleRepository;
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
   UserRepository userRepository;
   UserRoleRepository userRoleRepository;

    public RoleResponse create(RoleRequest request) {
        var role = roleMapper.toRole(request);

        var permissions = permissionRepository.findAllById(request.getPermissions());
        role.setPermissions(new HashSet<>(permissions));

        roleRepository.save(role);
        return roleMapper.toRoleResponse(role);
    }

    public UserRoleResponse createUserRole(UserRoleRequest request) {
        var user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTFOUND));

        var role = roleRepository.findById(request.getName())
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));

        // Tạo đối tượng UserRoleId để lưu khóa chính hỗn hợp
        var userRole = roleMapper.toUserRole(request, user, role);

        // Lưu vào bảng users_roles
        userRoleRepository.save(userRole);

        log.info(userRole.toString());
        log.info(roleMapper.toUserRoleResponse(userRole).toString());
        // Trả về phản hồi dạng UserRoleResponse
        return roleMapper.toUserRoleResponse(userRole);


    }

    public List<RoleResponse> getAll() {
        return roleRepository.findAll().stream().map(roleMapper::toRoleResponse).toList();
    }
    public void delete(String id) {
        roleRepository.deleteById(id);
    }
    }
