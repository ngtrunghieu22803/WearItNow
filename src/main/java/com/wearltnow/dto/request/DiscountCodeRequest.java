package com.wearltnow.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wearltnow.model.enums.DiscountType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DiscountCodeRequest {

    private String code;
    private BigDecimal amount;
    private Long usageLimit;
    private BigDecimal minOrderValue;
    private DiscountType type;  // Kiểu giảm giá (Phần trăm hoặc cố định)
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime startDate;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime endDate;
    private Long userGroupId;  // Nếu có nhóm khách hàng áp dụng
}
