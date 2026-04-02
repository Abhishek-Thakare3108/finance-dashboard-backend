package com.finance.dashboard.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class DashboardDto {
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal netBalance;
    private Map<String, BigDecimal> categoryTotals;
    private List<FinancialRecordDto.Response> recentTransactions;
    private Map<String, BigDecimal> monthlyTrends;
    private Map<String, BigDecimal> weeklyTrends;

    private DashboardDto(Builder b) {
        this.totalIncome = b.totalIncome; this.totalExpenses = b.totalExpenses;
        this.netBalance = b.netBalance; this.categoryTotals = b.categoryTotals;
        this.recentTransactions = b.recentTransactions;
        this.monthlyTrends = b.monthlyTrends; this.weeklyTrends = b.weeklyTrends;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private BigDecimal totalIncome; private BigDecimal totalExpenses; private BigDecimal netBalance;
        private Map<String, BigDecimal> categoryTotals;
        private List<FinancialRecordDto.Response> recentTransactions;
        private Map<String, BigDecimal> monthlyTrends; private Map<String, BigDecimal> weeklyTrends;

        public Builder totalIncome(BigDecimal v)                              { this.totalIncome = v; return this; }
        public Builder totalExpenses(BigDecimal v)                            { this.totalExpenses = v; return this; }
        public Builder netBalance(BigDecimal v)                               { this.netBalance = v; return this; }
        public Builder categoryTotals(Map<String, BigDecimal> v)             { this.categoryTotals = v; return this; }
        public Builder recentTransactions(List<FinancialRecordDto.Response> v){ this.recentTransactions = v; return this; }
        public Builder monthlyTrends(Map<String, BigDecimal> v)              { this.monthlyTrends = v; return this; }
        public Builder weeklyTrends(Map<String, BigDecimal> v)               { this.weeklyTrends = v; return this; }
        public DashboardDto build()                                           { return new DashboardDto(this); }
    }

    public BigDecimal getTotalIncome()                          { return totalIncome; }
    public BigDecimal getTotalExpenses()                        { return totalExpenses; }
    public BigDecimal getNetBalance()                           { return netBalance; }
    public Map<String, BigDecimal> getCategoryTotals()         { return categoryTotals; }
    public List<FinancialRecordDto.Response> getRecentTransactions() { return recentTransactions; }
    public Map<String, BigDecimal> getMonthlyTrends()          { return monthlyTrends; }
    public Map<String, BigDecimal> getWeeklyTrends()           { return weeklyTrends; }
}
