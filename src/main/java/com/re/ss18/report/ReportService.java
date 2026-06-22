package com.re.ss18.report;

import com.re.ss18.order.Order;
import com.re.ss18.order.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;

    public Map<String, BigDecimal> getRevenueReport(String type) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start;
        LocalDateTime end = now;
        String labelFormat;

        switch (type.toLowerCase()) {
            case "day":
                start = now.toLocalDate().atStartOfDay();
                labelFormat = "yyyy-MM-dd";
                break;
            case "year":
                start = now.with(TemporalAdjusters.firstDayOfYear()).toLocalDate().atStartOfDay();
                end = now.with(TemporalAdjusters.lastDayOfYear()).toLocalDate().atTime(23, 59, 59);
                labelFormat = "yyyy";
                break;
            case "month":
            default:
                start = now.with(TemporalAdjusters.firstDayOfMonth()).toLocalDate().atStartOfDay();
                end = now.with(TemporalAdjusters.lastDayOfMonth()).toLocalDate().atTime(23, 59, 59);
                labelFormat = "yyyy-MM";
                break;
        }

        BigDecimal revenue = orderRepository.sumTotalMoneyByDateRange(start, end);

        Map<String, BigDecimal> report = new LinkedHashMap<>();
        report.put("type", BigDecimal.valueOf(type.equals("day") ? 1 : type.equals("month") ? 2 : 3));
        report.put("revenue", revenue);
        report.put("startDate", BigDecimal.valueOf(start.toEpochSecond(java.time.ZoneOffset.UTC)));
        report.put("endDate", BigDecimal.valueOf(end.toEpochSecond(java.time.ZoneOffset.UTC)));

        return report;
    }
}
