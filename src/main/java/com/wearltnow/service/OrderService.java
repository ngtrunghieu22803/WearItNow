package com.wearltnow.service;

import com.wearltnow.constant.OrderStatus;
import com.wearltnow.dto.request.OrderRequest;
import com.wearltnow.dto.response.OrderResponse;
import com.wearltnow.mapper.OrderMapper;
import com.wearltnow.model.Order;
import com.wearltnow.model.OrderDetail;
import com.wearltnow.model.User;
import com.wearltnow.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final OrderMapper orderMapper;

    public OrderResponse createOrder(OrderRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Bước 1: Tạo Order nhưng chưa có OrderDetails và orderAmount
        Order order = orderMapper.mapToEntity(request, user);
        order.setStatus(OrderStatus.PENDING);

        // Lưu order trước để có ID
        orderRepository.save(order);

        // Bước 2: Map các OrderDetailRequest thành OrderDetail và gán Order
        List<OrderDetail> orderDetails = orderMapper.mapOrderDetailRequestsToEntities(
                request.getOrderDetails(), productRepository);

        // Gán Order vào từng OrderDetail và lưu chúng
        orderDetails.forEach(orderDetail -> orderDetail.setOrder(order));
        orderDetailRepository.saveAll(orderDetails);

        // Bước 3: Sau khi lưu OrderDetail, set lại vào Order
        order.setOrderDetails(orderDetails);

        // Bước 4: Tính toán lại orderAmount từ các OrderDetail
        order.setOrderAmount(orderDetails.stream()
                .map(detail -> detail.getPrice().multiply(
                        java.math.BigDecimal.valueOf(detail.getQuantity())))
                .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add));

        // Cập nhật lại Order với các chi tiết và số lượng đã tính toán
        orderRepository.save(order);

        // Sử dụng mapper để chuyển từ Order entity sang OrderResponseDTO
        return orderMapper.toOrderResponseDTO(order);
    }



    public List<OrderResponse> findAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(orderMapper::toOrderResponseDTO) // Chuyển đổi Order sang OrderResponse
                .collect(Collectors.toList());
    }


}
