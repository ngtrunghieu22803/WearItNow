package com.wearltnow.service;

import com.wearltnow.constant.OrderStatus;
import com.wearltnow.constant.PaymentStatus;
import com.wearltnow.dto.response.CartItemResponse;
import com.wearltnow.dto.response.OrderResponse;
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
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderService {
    OrderRepository orderRepository;
    ProductRepository productRepository;
    UserRepository userRepository;
    PaymentRepository paymentRepository;
    OrderDetailRepository orderDetailRepository;
    OrderMapper orderMapper;
    PaymentTypeRepository paymentTypeRepository;
    CartService cartService;


    @Transactional
    public OrderResponse createOrder(Long userId, Long paymentMethodId, List<CartItemResponse> cartItems) {
        // Tìm kiếm User từ userId
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Khởi tạo đối tượng Order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);

        // Tìm kiếm phương thức thanh toán từ paymentMethodId
        PaymentTypes paymentType = paymentTypeRepository.findById(paymentMethodId)
                .orElseThrow(() -> new RuntimeException("Payment type not found"));

        // Xác định trạng thái thanh toán dựa trên phương thức thanh toán
        String paymentStatus;
        if (paymentType.getPaymentTypeId() == 1) {
            paymentStatus = PaymentStatus.UNPAID;
        } else {
            paymentStatus = PaymentStatus.PAID;
        }

        List<OrderDetail> orderDetails;
        orderDetails = cartItems.stream()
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

        // Tính tổng số tiền của đơn hàng từ các OrderDetail
        BigDecimal totalAmount = orderDetails.stream()
                .map(detail -> detail.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Đặt tổng số tiền vào Order
        order.setOrderAmount(totalAmount);

        // Khởi tạo Payment và gán tổng số tiền
        Payment payment = Payment.builder()
                .order(order) // Liên kết Payment với Order
                .paymentType(paymentType) // Gán phương thức thanh toán
                .amount(totalAmount) // Đặt số tiền của Payment
                .paymentStatus(paymentStatus) // Đặt trạng thái thanh toán
                .build();

        // Gán Payment vào Order
        order.setPayment(payment);

        // Lưu Order và Payment
        orderRepository.save(order);

        // Xóa giỏ hàng sau khi đặt hàng thành công
        cartService.clearCart(userId);

        // Trả về đối tượng OrderResponse sau khi tạo đơn hàng thành công
        return orderMapper.toOrderResponseDTO(order);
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
}
