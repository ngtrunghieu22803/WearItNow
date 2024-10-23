package com.wearltnow.dto.request;

import lombok.Data;

@Data
public class CheckoutDto {
    private CheckoutRequest checkoutRequest;
    private AddressRequest addressRequest;
}
