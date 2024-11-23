package com.wearltnow.repository;

import com.wearltnow.dto.response.UserAddressGroupResponse;
import com.wearltnow.model.UserAddressGroup;
import io.lettuce.core.dynamic.annotation.Param;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAddressGroupRepository extends JpaRepository<UserAddressGroup, Integer>, JpaSpecificationExecutor<UserAddressGroup> {
    Optional<List<UserAddressGroup>> findByUser_UserId(Long userId);
    List<UserAddressGroup> findAllByUser_UserIdAndIsActiveTrue(Long userId);
    Optional<UserAddressGroup> findByUserUserIdAndIsActive(Long userId, Boolean isActive);
    Optional<UserAddressGroup> findById(Long id);

}