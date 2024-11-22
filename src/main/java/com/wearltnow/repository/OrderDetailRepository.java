package com.wearltnow.repository;

import com.wearltnow.dto.response.ProductStatsResponse;
import com.wearltnow.model.OrderDetail;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    @Query("SELECT new com.wearltnow.dto.response.ProductStatsResponse(od.product.name, SUM(od.quantity), SUM(CAST(od.quantity * od.price AS double)))" +
            "FROM OrderDetail od " +
            "WHERE od.createdAt BETWEEN :startDate AND :endDate " +
            "GROUP BY od.product.name " +
            "ORDER BY SUM(od.quantity) DESC")
    List<ProductStatsResponse> findProductSalesStatsByDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);

    @Query("SELECT new com.wearltnow.dto.response.ProductStatsResponse(od.product.name, SUM(od.quantity), SUM(CAST(od.quantity * od.product.price AS double))) " +
            "FROM OrderDetail od " +
            "GROUP BY od.product.name " +
            "ORDER BY SUM(od.quantity) DESC")
    List<ProductStatsResponse> findProductSalesStats();
}
