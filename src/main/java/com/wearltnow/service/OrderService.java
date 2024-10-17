package com.wearltnow.service;

import com.wearltnow.constant.OrderStatus;
import com.wearltnow.constant.PaymentStatus;
import com.wearltnow.dto.PageResponse;
import com.wearltnow.dto.request.GhnOrderRequest;
import com.wearltnow.dto.response.CartItemResponse;
import com.wearltnow.dto.response.GhnOrderResponse;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.dto.response.UserResponse;
import com.wearltnow.exception.AppException;
import com.wearltnow.exception.ErrorCode;
import com.wearltnow.mapper.OrderMapper;
import com.wearltnow.model.*;
import com.wearltnow.repository.*;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderService {
    GhnService ghnService;
    OrderRepository orderRepository;
    ProductRepository productRepository;
    UserRepository userRepository;
    PaymentRepository paymentRepository;
    OrderDetailRepository orderDetailRepository;
    OrderMapper orderMapper;
    PaymentTypeRepository paymentTypeRepository;
    CartService cartService;
    UserAddressGroupRepository userAddressGroupRepository;


    @Transactional
    public OrderResponse createOrder(Long userId, Long paymentMethodId, List<CartItemResponse> cartItems) {
        // Tìm kiếm User từ userId
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        UserAddressGroup userAddressGroup = userAddressGroupRepository.findByUserUserIdAndIsActive(userId, true)
                .orElseThrow(() -> new AppException(ErrorCode.USER_ADDRESS_NOTFOUND));
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);

        // Tìm kiếm phương thức thanh toán từ paymentMethodId
        PaymentTypes paymentType = paymentTypeRepository.findById(paymentMethodId)
                .orElseThrow(() -> new RuntimeException("Payment type not found"));

        // Xác định trạng thái thanh toán
        String paymentStatus = paymentType.getPaymentTypeId() == 1 ? PaymentStatus.UNPAID : PaymentStatus.PAID;

        List<OrderDetail> orderDetails = cartItems.stream()
                .map(cartItem -> {
                    Product product = productRepository.findById(cartItem.getProductId())
                            .orElseThrow(() -> new RuntimeException("Product not found with id: " + cartItem.getProductId()));
                    OrderDetail orderDetail = new OrderDetail();
                    orderDetail.setProduct(product);
                    orderDetail.setPrice(cartItem.getProductPrice());
                    orderDetail.setQuantity(cartItem.getQuantity());
                    orderDetail.setOrder(order);
                    return orderDetail;
                }).collect(Collectors.toList());

        orderDetailRepository.saveAll(orderDetails);

        // Tính tổng số tiền của đơn hàng
        BigDecimal totalAmount = orderDetails.stream()
                .map(detail -> detail.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setOrderAmount(totalAmount);
        order.setOrderDetails(orderDetails);
        // Khởi tạo Payment
        Payment payment = Payment.builder()
                .order(order)
                .paymentType(paymentType)
                .amount(totalAmount)
                .paymentStatus(paymentStatus)
                .build();

        order.setPayment(payment);

        // Lưu Order và Payment
        orderRepository.save(order);

        // Xóa giỏ hàng
        cartService.clearCart(userId);

        // Gửi đơn hàng tới GHN
        GhnOrderRequest ghnOrderRequest = new GhnOrderRequest();
        ghnOrderRequest.setCod_amount(totalAmount.intValue());

        List<GhnProduct> ghnProducts = orderDetails.stream()
                .map(detail -> {
                    GhnProduct ghnProduct = new GhnProduct();
                    ghnProduct.setName(detail.getProduct().getName());
                    ghnProduct.setQuantity(detail.getQuantity());
                    ghnProduct.setPrice(detail.getPrice().intValue());
                    return ghnProduct;
                }).collect(Collectors.toList());

        ghnOrderRequest.setItems(ghnProducts);
        ghnOrderRequest.setTo_name(userAddressGroup.getToName());
        ghnOrderRequest.setTo_phone(userAddressGroup.getToPhone());
        ghnOrderRequest.setTo_ward_code(userAddressGroup.getToWardCode());
        ghnOrderRequest.setTo_address(userAddressGroup.getToAddress());
        ghnOrderRequest.setContent("acb");
        ghnOrderRequest.setTo_district_id(userAddressGroup.getToDistrictId());

        GhnOrderResponse ghnResponse = ghnService.createOrder(ghnOrderRequest);
        if (ghnResponse.getCode() == 200) {
            order.setOrder_code(ghnResponse.getData().getOrderCode());
        } else {
            // Xử lý lỗi nếu không thành công
            throw new RuntimeException("Failed to create order with GHN: " + ghnResponse.getMessage());
        }

        OrderResponse orderResponse = orderMapper.toOrderResponseDTO(order);
        orderResponse.setOrder_code(order.getOrder_code());

        return orderResponse;
    }

    public OrderResponse confirmOrder(Long orderId) {
        // Lấy đơn hàng từ cơ sở dữ liệu
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOTFOUND));
        order.setStatus(OrderStatus.CONFIRMED);
        Order updatedOrder = orderRepository.save(order);

        // Chuyển đổi sang OrderResponse (nếu cần)
        return orderMapper.toOrderResponseDTO(updatedOrder);
    }


    public List<OrderResponse> findAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(orderMapper::toOrderResponseDTO) // Chuyển đổi Order sang OrderResponse
                .collect(Collectors.toList());
    }
    public PageResponse<OrderResponse> getAllOrders(int page, int size){
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page - 1, size, sort);

        var pageData = orderRepository.findAll(pageable);
        return PageResponse.<OrderResponse>builder()
                .currentPage(page)
                .pageSize(pageData.getSize())
                .totalPages(pageData.getTotalPages())
                .totalElements(pageData.getTotalElements())
                .data(pageData.getContent().stream().map(orderMapper::toOrderResponseDTO).toList())
                .build();
    }
    public PageResponse<OrderResponse> findOrdersByUserId(Long userId,int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page - 1, size, sort);

        var pageData = orderRepository.findByUser_UserId(userId,pageable);
        return PageResponse.<OrderResponse>builder()
                .currentPage(page)
                .pageSize(pageData.getSize())
                .totalPages(pageData.getTotalPages())
                .totalElements(pageData.getTotalElements())
                .data(pageData.getContent().stream().map(orderMapper::toOrderResponseDTO).toList())
                .build();
    }
}
