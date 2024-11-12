package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.response.StatisticsResponse;
import com.wearltnow.service.StatisticsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    // Thống kê tổng số đơn hàng có thể lọc theo ngày, khách hàng và sản phẩm
    @GetMapping("/orders")
    public ApiResponse<StatisticsResponse> getOrderStatistics(
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long productId) {

        StatisticsResponse response = statisticsService.countTotalOrders(fromDate, toDate, customerId, productId);
        return ApiResponse.<StatisticsResponse>builder()
                .result(response)
                .build();
    }

    // Thống kê tổng doanh thu có thể lọc theo ngày, khách hàng và sản phẩm
    @GetMapping("/revenue")
    public ApiResponse<StatisticsResponse> getRevenueStatistics(
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long productId) {

        StatisticsResponse response = statisticsService.calculateTotalRevenue(fromDate, toDate, customerId, productId);
        return ApiResponse.<StatisticsResponse>builder()
                .result(response)
                .build();
    }

    // Thống kê tổng số khách hàng
    @GetMapping("/customers")
    public ApiResponse<StatisticsResponse> getCustomerStatistics(
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate
    ) {
        StatisticsResponse response = statisticsService.getCustomerStatistics(fromDate, toDate);
        return ApiResponse.<StatisticsResponse>builder()
                .result(response)
                .build();
    }

    @GetMapping("/new-customers")
    public ApiResponse<StatisticsResponse> getNewCustomersStatistics(
            @RequestParam(value = "fromDate", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate) {
        if (fromDate == null) {
            fromDate = LocalDate.now();
        }
        if (toDate == null) {
            toDate = LocalDate.now();
        }
        StatisticsResponse response = statisticsService.countNewCustomers(fromDate, toDate);
        return ApiResponse.<StatisticsResponse>builder()
                .result(response)
                .build();
    }

    // StatisticsController.java
    @GetMapping("/product-quantity")
    public ApiResponse<StatisticsResponse> getProductQuantityStatistics(
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate) {

        StatisticsResponse response = statisticsService.countTotalQuantityByProductId(productId, fromDate, toDate);
        return ApiResponse.<StatisticsResponse>builder()
                .result(response)
                .build();
    }
}
