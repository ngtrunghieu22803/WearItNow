package com.wearltnow.service;

import com.wearltnow.dto.response.StatisticsResponse;
import com.wearltnow.model.Order;
import com.wearltnow.repository.StatisticsRepository;
import com.wearltnow.specification.OrderSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class StatisticsService {
    private final StatisticsRepository statisticsRepository;

    @Autowired
    public StatisticsService(StatisticsRepository statisticsRepository) {
        this.statisticsRepository = statisticsRepository;
    }

    // Thống kê tổng số đơn hàng có thể lọc theo ngày, khách hàng và sản phẩm
    public StatisticsResponse countTotalOrders(LocalDate fromDate, LocalDate toDate, Long customerId, Long productId) {
        Specification<Order> spec = Specification.where(null);

        if (fromDate != null && toDate != null) {
            spec = spec.and(OrderSpecification.createdBetween(fromDate, toDate));
        }
        if (customerId != null) {
            spec = spec.and(OrderSpecification.hasCustomerId(customerId));
        }
        if (productId != null) {
            spec = spec.and(OrderSpecification.hasProductId(productId));
        }

        Long totalOrders = statisticsRepository.count(spec);
        return new StatisticsResponse("Tổng đơn hàng",totalOrders);
    }

    // Thống kê tổng doanh thu có thể lọc theo ngày, khách hàng và sản phẩm
    public StatisticsResponse calculateTotalRevenue(LocalDate fromDate, LocalDate toDate, Long customerId, Long productId) {
        Specification<Order> spec = Specification.where(null);

        if (fromDate != null && toDate != null) {
            spec = spec.and(OrderSpecification.createdBetween(fromDate, toDate));
        }
        if (customerId != null) {
            spec = spec.and(OrderSpecification.hasCustomerId(customerId));
        }
        if (productId != null) {
            spec = spec.and(OrderSpecification.hasProductId(productId));
        }

        List<Order> orders = statisticsRepository.findAll(spec);
        BigDecimal totalRevenue = orders.stream()
                .map(Order::getOrderAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new StatisticsResponse("Tổng doanh thu" ,totalRevenue);
    }

    // Thống kê tổng số khách hàng
    public StatisticsResponse getCustomerStatistics(LocalDate fromDate, LocalDate toDate) {
        Long totalCustomers = statisticsRepository.countDistinctUserId(fromDate, toDate);
        return new StatisticsResponse("Tổng khách hàng", totalCustomers);
    }

    public StatisticsResponse countNewCustomers(LocalDate fromDate, LocalDate toDate) {
        Long newCustomers = statisticsRepository.countNewCustomers(fromDate, toDate);
        return new StatisticsResponse("Khách hàng mới", newCustomers);
    }

    // StatisticsService.java
    public StatisticsResponse countTotalQuantityByProductId(Long productId, LocalDate fromDate, LocalDate toDate) {
        Specification<Order> spec = Specification.where(null);

        // Nếu không truyền ngày thì mặc định là từ ngày đầu tiên đến ngày cuối cùng có trong dữ liệu
        if (fromDate == null) {
            fromDate = statisticsRepository.findEarliestOrderDate().orElse(LocalDate.now());
        }
        if (toDate == null) {
            toDate = statisticsRepository.findLatestOrderDate().orElse(LocalDate.now());
        }

        // Áp dụng bộ lọc thời gian
        spec = spec.and(OrderSpecification.createdBetween(fromDate, toDate));

        // Áp dụng bộ lọc theo productId
        if (productId != null) {
            spec = spec.and(OrderSpecification.hasProductId(productId));
        }

        List<Order> orders = statisticsRepository.findAll(spec);

        // Tính tổng số lượng sản phẩm theo productId
        Long totalQuantity = orders.stream()
                .flatMap(order -> order.getOrderDetails().stream())  // Lấy orderDetails từ từng order
                .filter(detail -> detail.getProduct().getProductId().equals(productId))  // Lọc productId
                .mapToLong(detail -> detail.getQuantity())  // Lấy số lượng từ detail
                .sum();

        return new StatisticsResponse("Tổng số lượng sản phẩm", totalQuantity);
    }
}
