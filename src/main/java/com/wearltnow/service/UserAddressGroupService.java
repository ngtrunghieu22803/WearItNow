package com.wearltnow.service;

import com.wearltnow.dto.request.UserAddressGroupCreationRequest;
import com.wearltnow.dto.request.UserAddressGroupUpdationRequest;
import com.wearltnow.dto.response.UserAddressGroupResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.UserAddressGroupMapper;
import com.wearltnow.model.UserAddressGroup;
import com.wearltnow.repository.UserAddressGroupRepository;
import com.wearltnow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserAddressGroupService {

    @Autowired
    private UserAddressGroupRepository userAddressGroupRepository;
    @Autowired
    private UserAddressGroupMapper userAddressGroupMapper;
    @Autowired
    private UserRepository userRepository;

    // Lấy tất cả địa chỉ
    public List<UserAddressGroupResponse> findAll() {
        return userAddressGroupRepository.findAll().stream()
                .map(userAddressGroupMapper::toUserAddressGroupResponse)
                .collect(Collectors.toList());
    }




    // Lưu địa chỉ mới
    public UserAddressGroupResponse create(UserAddressGroupCreationRequest request) {
        if (request.getUserId() == null) {
            throw new AppException(ErrorCode.USER_NOTFOUND);
        }

        // Tìm tất cả bản ghi với userId và isActive là true
        List<UserAddressGroup> existingActiveGroups = userAddressGroupRepository.findAllByUser_UserIdAndIsActiveTrue(request.getUserId());
        for (UserAddressGroup activeGroup : existingActiveGroups) {
            activeGroup.setIsActive(false);
            userAddressGroupRepository.save(activeGroup);
        }

        UserAddressGroup userAddressGroup = userAddressGroupMapper.toUserAddressGroup(request);
        userAddressGroup.setIsActive(true); // Đảm bảo giá trị isActive là true
        userAddressGroup = userAddressGroupRepository.save(userAddressGroup);
        return userAddressGroupMapper.toUserAddressGroupResponse(userAddressGroup);
    }

    public UserAddressGroupResponse update(Long id, UserAddressGroupUpdationRequest updatedAddressRequest) {
        userAddressGroupRepository.findById(id).orElseThrow(
                () -> new AppException(ErrorCode.USER_ADDRESS_NOTFOUND)
        );
        boolean userExists = userRepository.existsById(updatedAddressRequest.getUserId());
        if (!userExists) {
            throw new AppException(ErrorCode.USER_NOTFOUND);  // ErrorCode.USER_NOT_FOUND có thể là mã lỗi khi không tìm thấy người dùng
        }
        return userAddressGroupRepository.findById(id)
                .map(existingAddress -> {
                    // Cập nhật tất cả các bản ghi khác với isActive = false
                    userAddressGroupRepository.updateAllIsActiveFalseExcept(id);

                    // Cập nhật các thuộc tính khác của UserAddressGroup
                    userAddressGroupMapper.updateUserAddressGroup(existingAddress, updatedAddressRequest);

                    // Đảm bảo isActive của bản ghi hiện tại là true
                    existingAddress.setIsActive(true);

                    // Lưu và trả về đối tượng đã cập nhật
                    return userAddressGroupMapper.toUserAddressGroupResponse(
                            userAddressGroupRepository.save(existingAddress)
                    );
                })
                .orElseThrow(() -> new AppException(ErrorCode.USER_ADDRESS_NOTFOUND));

    }

    public UserAddressGroup updateStatus(Long id, Boolean status) {
        UserAddressGroup existingAddress = userAddressGroupRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_ADDRESS_NOTFOUND));

        if (status) {
            // Nếu trạng thái được cập nhật thành true, cần vô hiệu hóa tất cả các nhóm còn lại
            Long userId = existingAddress.getUser().getUserId();
            List<UserAddressGroup> existingActiveGroups = userAddressGroupRepository.findAllByUser_UserIdAndIsActiveTrue(userId);
            for (UserAddressGroup activeGroup : existingActiveGroups) {
                activeGroup.setIsActive(false);
                userAddressGroupRepository.save(activeGroup);
            }
        }

        // Cập nhật trạng thái cho nhóm địa chỉ
        existingAddress.setIsActive(status); // Cập nhật trạng thái
        return userAddressGroupRepository.save(existingAddress);
    }

    // Xóa địa chỉ theo ID
    public void deleteById(Integer id) {
        userAddressGroupRepository.deleteById(id);
    }

    public List<UserAddressGroupResponse> findByUserId(Long userId) {
        // Lấy danh sách UserAddressGroup từ repository
        List<UserAddressGroup> userAddressGroups = userAddressGroupRepository.findByUser_UserId(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_ADDRESS_NOTFOUND));

        // Chuyển đổi danh sách UserAddressGroup thành danh sách UserAddressGroupResponse
        return userAddressGroupMapper.toUserAddressGroupResponseList(userAddressGroups);
    }


}
