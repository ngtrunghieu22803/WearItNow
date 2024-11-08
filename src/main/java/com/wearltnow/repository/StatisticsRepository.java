package com.wearltnow.repository;

import com.wearltnow.model.Order;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface StatisticsRepository extends JpaRepository<Order, Long>, JpaSpecificationExecutor<Order> {

    Long countDistinctByUser(Specification<Order> spec);
}
