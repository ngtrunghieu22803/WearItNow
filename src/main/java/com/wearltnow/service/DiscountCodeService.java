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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DiscountCodeService {

    @Autowired
    private DiscountCodeRepository discountCodeRepository;
    @Autowired
    private UserGroupRepository userGroupRepository;
    @Autowired
    private DiscountCodeMapper discountCodeMapper;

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
        if (discountCode.getUserGroup() != null) {
            return discountCode.getUserGroup().equals(user.getUserGroup());
        }
        return true; // Nếu không có nhóm khách hàng áp dụng, coi như mã giảm giá có thể áp dụng cho tất cả người dùng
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

    public List<DiscountCode> findDiscountCodesForUser(User user) {
        // Tìm tất cả các mã giảm giá mà nhóm người dùng có thể áp dụng
        return discountCodeRepository.findAll().stream()
                .filter(discountCode -> isDiscountValidForUser(discountCode, user))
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
}
