package com.wearltnow.service;

import com.wearltnow.dto.request.DiscountCodeRequest;
import com.wearltnow.dto.response.DiscountCodeResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.DiscountCodeMapper;
import com.wearltnow.model.DiscountCode;
import com.wearltnow.model.User;
import com.wearltnow.model.UserGroup;
import com.wearltnow.model.enums.DiscountStatus;
import com.wearltnow.model.enums.DiscountType;
import com.wearltnow.repository.DiscountCodeRepository;
import com.wearltnow.repository.UserGroupRepository;
import com.wearltnow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DiscountCodeService {

    @Autowired
    private DiscountCodeRepository discountCodeRepository;
    @Autowired
    private UserGroupRepository userGroupRepository;
    @Autowired
    private DiscountCodeMapper discountCodeMapper;
    @Autowired
    private UserRepository userRepository;

    // Kiểm tra mã giảm giá có hợp lệ không (theo nhóm khách hàng và thời gian)
    public boolean isDiscountValid(DiscountCode discountCode, User user) {
        if (discountCode.getStatus() == DiscountStatus.INACTIVE) {
            return false;  // Nếu mã giảm giá không hoạt động
        }

        // Kiểm tra ngày hiệu lực của mã giảm giá
        if (LocalDateTime.now().isBefore(discountCode.getStartDate()) || LocalDateTime.now().isAfter(discountCode.getEndDate())) {
            return false;  // Mã giảm giá đã hết hạn hoặc chưa bắt đầu
        }

        // Kiểm tra nhóm khách hàng của mã giảm giá và người dùng
        return isDiscountValidForUser(discountCode, user);
    }

    // Kiểm tra xem mã giảm giá có thể áp dụng cho nhóm khách hàng của người dùng không
    private boolean isDiscountValidForUser(DiscountCode discountCode, User user) {
        // Kiểm tra nếu mã giảm giá được gán cho một nhóm người dùng cụ thể
        if (discountCode.getUserGroup() != null) {
            // Kiểm tra nếu người dùng thuộc nhóm người dùng yêu cầu và nếu mã giảm giá được gán cho người dùng đó
            return discountCode.getUserGroup().equals(user.getUserGroup()) &&
                    discountCode.getUsers().contains(user);
        }
        // Nếu mã giảm giá không có nhóm người dùng cụ thể, chỉ kiểm tra xem mã giảm giá có được gán cho người dùng đó không
        return discountCode.getUsers().contains(user);
    }


    // Tìm mã giảm giá theo mã
    public Optional<DiscountCode> findDiscountCodeByCode(String code) {
        return discountCodeRepository.findByCode(code);
    }

    // Áp dụng mã giảm giá vào đơn hàng
    public BigDecimal applyDiscount(DiscountCode discountCode, BigDecimal orderAmount) {
        if (discountCode.getType().equals(DiscountType.PERCENTAGE)) {
            return orderAmount.subtract(orderAmount.multiply(discountCode.getAmount().divide(BigDecimal.valueOf(100))));
        } else if (discountCode.getType().equals(DiscountType.FIXED)) {
            return orderAmount.subtract(discountCode.getAmount());
        }
        return BigDecimal.ZERO;
    }

    public List<DiscountCodeResponse> findDiscountCodesForUser(User user) {
        return discountCodeRepository.findAll().stream()
                .filter(discountCode -> isDiscountValidForUser(discountCode, user))
                .map(discountCode -> DiscountCodeMapper.INSTANCE.toDTO(discountCode))
                .collect(Collectors.toList());
    }


    public DiscountCodeResponse createDiscountCode(DiscountCodeRequest discountCodeRequest) {

        // Kiểm tra xem mã giảm giá có bị trùng lặp không
        Optional<DiscountCode> existingDiscountCode = discountCodeRepository.findByCode(discountCodeRequest.getCode());
        if (existingDiscountCode.isPresent()) {
            throw new AppException(ErrorCode.DISCOUNT_CODE_EXISTS);
        }

        // Kiểm tra nhóm người dùng hợp lệ
        UserGroup userGroup = null;
        if (discountCodeRequest.getUserGroupId() != null) {
            userGroup = userGroupRepository.findById(discountCodeRequest.getUserGroupId())
                    .orElseThrow(() -> new AppException(ErrorCode.USER_GROUP_NOTFOUND));
        }

        // Ánh xạ DiscountCodeRequest thành DiscountCode (Entity)
        DiscountCode discountCode = discountCodeMapper.toEntity(discountCodeRequest);
        discountCode.setStatus(DiscountStatus.ACTIVE);
        discountCode.setUserGroup(userGroup);

        // Lưu vào cơ sở dữ liệu
        DiscountCode savedDiscountCode = discountCodeRepository.save(discountCode);

        // Trả về DTO
        return discountCodeMapper.toDTO(savedDiscountCode);
    }

    public void addUsersToDiscountCode(Long discountCodeId, List<Long> userIds) {
        DiscountCode discountCode = discountCodeRepository.findById(discountCodeId)
                .orElseThrow(() -> new RuntimeException("Discount code not found"));

        Set<User> users = new HashSet<>(userRepository.findAllById(userIds));
        if (users.size() != userIds.size()) {
            throw new AppException(ErrorCode.SOME_USER_NOT_FOUND);
        }

        discountCode.getUsers().addAll(users);
        discountCodeRepository.save(discountCode);
    }
}
