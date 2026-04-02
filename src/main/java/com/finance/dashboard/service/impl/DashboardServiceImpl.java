package com.finance.dashboard.service.impl;

import com.finance.dashboard.dto.DashboardDto;
import com.finance.dashboard.dto.FinancialRecordDto;
import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.repository.FinancialRecordRepository;
import com.finance.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final FinancialRecordRepository repository;

    @Autowired
    public DashboardServiceImpl(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    @Override
    public DashboardDto getSummary() {
        BigDecimal totalIncome = repository.sumByType(FinancialRecord.RecordType.INCOME);
        BigDecimal totalExpenses = repository.sumByType(FinancialRecord.RecordType.EXPENSE);

        Map<String, BigDecimal> categoryTotals = toMap(repository.sumByCategory());
        Map<String, BigDecimal> monthlyTrends = toMap(repository.monthlyTrends());
        Map<String, BigDecimal> weeklyTrends = toMap(repository.weeklyTrends());

        List<FinancialRecordDto.Response> recent = repository
                .findRecentTransactions(PageRequest.of(0, 10))
                .stream()
                .map(r -> FinancialRecordDto.Response.builder()
                        .id(r.getId()).amount(r.getAmount()).type(r.getType())
                        .category(r.getCategory()).transactionDate(r.getTransactionDate())
                        .description(r.getDescription()).createdBy(r.getCreatedBy())
                        .createdAt(r.getCreatedAt()).updatedAt(r.getUpdatedAt())
                        .build())
                .collect(Collectors.toList());

        return DashboardDto.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .netBalance(totalIncome.subtract(totalExpenses))
                .categoryTotals(categoryTotals)
                .recentTransactions(recent)
                .monthlyTrends(monthlyTrends)
                .weeklyTrends(weeklyTrends)
                .build();
    }

    private Map<String, BigDecimal> toMap(List<Object[]> rows) {
        Map<String, BigDecimal> map = new LinkedHashMap<>();
        for (Object[] row : rows) {
            map.put(String.valueOf(row[0]), (BigDecimal) row[1]);
        }
        return map;
    }
}
