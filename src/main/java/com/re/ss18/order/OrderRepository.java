package com.re.ss18.order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT COALESCE(SUM(o.totalMoney), 0) FROM Order o WHERE o.status = 'COMPLETED' AND o.createdDate BETWEEN :start AND :end")
    BigDecimal sumTotalMoneyByDateRange(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    List<Order> findByUserOrderByCreatedDateDesc(User user);
}
