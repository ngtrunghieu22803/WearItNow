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


}
